import React, { useState, useEffect } from 'react';
import { 
  Stethoscope, Calendar, CreditCard, User as UserIcon, 
  Search, Clock, MapPin, CheckCircle, AlertCircle, LogOut,
  Hospital, Phone, ShieldCheck
} from 'lucide-react';
import { authApi, doctorApi, appointmentApi, billingApi } from './services/api';

export default function App() {
  const [activeTab, setActiveTab] = useState('doctors');
  const [user, setUser] = useState(() => {
    const saved = localStorage.getItem('curesync_user');
    return saved ? JSON.parse(saved) : null;
  });

  // Data states
  const [doctors, setDoctors] = useState([]);
  const [searchQuery, setSearchQuery] = useState('');
  const [appointments, setAppointments] = useState([]);
  const [bills, setBills] = useState([]);
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState({ type: '', text: '' });

  // Booking modal state
  const [selectedDoctor, setSelectedDoctor] = useState(null);
  const [bookingDate, setBookingDate] = useState(new Date(Date.now() + 86400000).toISOString().split('T')[0]);
  const [availableSlots, setAvailableSlots] = useState([]);
  const [selectedSlot, setSelectedSlot] = useState('');
  const [reason, setReason] = useState('');

  // Auth modal state
  const [showAuthModal, setShowAuthModal] = useState(false);
  const [authMode, setAuthMode] = useState('login'); // 'login' or 'register'
  const [authForm, setAuthForm] = useState({ name: '', email: '', password: '', role: 'PATIENT' });

  useEffect(() => {
    fetchDoctors();
  }, []);

  useEffect(() => {
    if (user) {
      if (activeTab === 'appointments') fetchAppointments();
      if (activeTab === 'billing') fetchBills();
    }
  }, [user, activeTab]);

  const showNotification = (type, text) => {
    setMessage({ type, text });
    setTimeout(() => setMessage({ type: '', text: '' }), 4000);
  };

  const fetchDoctors = async () => {
    setLoading(true);
    try {
      const res = await doctorApi.getAll();
      setDoctors(res.data);
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleSearch = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      if (!searchQuery.trim()) {
        fetchDoctors();
      } else {
        const res = await doctorApi.search(searchQuery);
        setDoctors(res.data);
      }
    } catch (err) {
      showNotification('danger', 'Search failed');
    } finally {
      setLoading(false);
    }
  };

  const fetchAppointments = async () => {
    if (!user) return;
    try {
      const res = await appointmentApi.getByPatient(user.id || 1);
      setAppointments(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const fetchBills = async () => {
    if (!user) return;
    try {
      const res = await billingApi.getByPatient(user.id || 1);
      setBills(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const openBookingModal = async (doctor) => {
    if (!user) {
      setShowAuthModal(true);
      return;
    }
    setSelectedDoctor(doctor);
    fetchSlots(doctor.id, bookingDate);
  };

  const fetchSlots = async (doctorId, date) => {
    try {
      const res = await doctorApi.getAvailableSlots(doctorId, date);
      setAvailableSlots(res.data);
      if (res.data.length > 0) setSelectedSlot(res.data[0].startTime);
    } catch (err) {
      setAvailableSlots([]);
    }
  };

  const handleBookAppointment = async () => {
    if (!selectedSlot) {
      showNotification('danger', 'Please select a time slot');
      return;
    }
    try {
      const payload = {
        patientId: user.id || 1,
        doctorId: selectedDoctor.id,
        appointmentDate: bookingDate,
        appointmentTime: selectedSlot.length === 5 ? `${selectedSlot}:00` : selectedSlot,
        reason: reason || 'General Consultation'
      };
      const res = await appointmentApi.create(payload);
      
      // Also automatically create pending bill for convenience
      await billingApi.create({
        appointmentId: res.data.id,
        patientId: user.id || 1,
        doctorId: selectedDoctor.id,
        consultationFee: selectedDoctor.consultationFee,
        additionalCharges: 0
      });

      showNotification('success', 'Appointment booked successfully!');
      setSelectedDoctor(null);
      setReason('');
      if (activeTab === 'appointments') fetchAppointments();
    } catch (err) {
      showNotification('danger', err.response?.data?.message || 'Booking failed');
    }
  };

  const handleAuth = async (e) => {
    e.preventDefault();
    try {
      if (authMode === 'login') {
        const res = await authApi.login({ email: authForm.email, password: authForm.password });
        const userData = { email: authForm.email, token: res.data.token, id: res.data.userId || 1, role: res.data.role || 'PATIENT' };
        localStorage.setItem('curesync_token', res.data.token);
        localStorage.setItem('curesync_user', JSON.stringify(userData));
        setUser(userData);
        setShowAuthModal(false);
        showNotification('success', 'Logged in successfully!');
      } else {
        await authApi.register(authForm);
        showNotification('success', 'Account created! Please log in.');
        setAuthMode('login');
      }
    } catch (err) {
      showNotification('danger', err.response?.data?.message || 'Authentication error');
    }
  };

  const handlePayBill = async (billId) => {
    try {
      await billingApi.pay(billId, 'UPI');
      showNotification('success', 'Payment successful via UPI!');
      fetchBills();
    } catch (err) {
      showNotification('danger', 'Payment failed');
    }
  };

  const handleLogout = () => {
    localStorage.removeItem('curesync_token');
    localStorage.removeItem('curesync_user');
    setUser(null);
    showNotification('success', 'Logged out successfully');
  };

  return (
    <div className="app-container">
      {/* Top Navigation */}
      <nav className="navbar">
        <div className="brand">
          <Stethoscope size={28} />
          <span>CureSync</span>
        </div>
        <div className="nav-links">
          <span 
            className={`nav-item ${activeTab === 'doctors' ? 'active' : ''}`}
            onClick={() => setActiveTab('doctors')}
          >
            Doctors & Hospitals
          </span>
          <span 
            className={`nav-item ${activeTab === 'appointments' ? 'active' : ''}`}
            onClick={() => {
              if (!user) { setShowAuthModal(true); return; }
              setActiveTab('appointments');
            }}
          >
            My Appointments
          </span>
          <span 
            className={`nav-item ${activeTab === 'billing' ? 'active' : ''}`}
            onClick={() => {
              if (!user) { setShowAuthModal(true); return; }
              setActiveTab('billing');
            }}
          >
            Invoices & Payments
          </span>

          {user ? (
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem' }}>
              <span style={{ fontSize: '0.9rem', fontWeight: 600, color: 'var(--primary)' }}>
                Hi, {user.email?.split('@')[0]}
              </span>
              <button className="btn btn-outline btn-sm" onClick={handleLogout}>
                <LogOut size={16} /> Logout
              </button>
            </div>
          ) : (
            <button className="btn btn-primary btn-sm" onClick={() => setShowAuthModal(true)}>
              <UserIcon size={16} /> Login / Register
            </button>
          )}
        </div>
      </nav>

      {/* Global Toast Notification */}
      {message.text && (
        <div style={{
          position: 'fixed',
          top: '80px',
          right: '20px',
          background: message.type === 'success' ? '#10b981' : '#ef4444',
          color: 'white',
          padding: '0.75rem 1.25rem',
          borderRadius: '8px',
          boxShadow: 'var(--shadow-lg)',
          zIndex: 1000,
          display: 'flex',
          alignItems: 'center',
          gap: '0.5rem'
        }}>
          {message.type === 'success' ? <CheckCircle size={18} /> : <AlertCircle size={18} />}
          <span>{message.text}</span>
        </div>
      )}

      {/* Main Content Area */}
      <main className="main-content">
        {/* DOCTORS TAB */}
        {activeTab === 'doctors' && (
          <div>
            <div className="hero">
              <div>
                <h1>Find Top Doctors in Vijayawada</h1>
                <p>Book verified hospital appointments with zero waiting time.</p>
              </div>
              <ShieldCheck size={72} opacity={0.8} />
            </div>

            {/* Search Box */}
            <form className="search-bar-card" onSubmit={handleSearch}>
              <Search size={20} color="var(--text-muted)" />
              <input 
                type="text" 
                className="input-field"
                placeholder="Search by specialization (e.g. Cardiology, Neurology, Pediatrics, Orthopedics)..."
                value={searchQuery}
                onChange={(e) => setSearchQuery(e.target.value)}
              />
              <button type="submit" className="btn btn-primary">Search</button>
              {searchQuery && (
                <button 
                  type="button" 
                  className="btn btn-outline" 
                  onClick={() => { setSearchQuery(''); fetchDoctors(); }}
                >
                  Reset
                </button>
              )}
            </form>

            {/* Doctor Cards */}
            <h2 style={{ marginBottom: '1.25rem', fontSize: '1.4rem' }}>Available Specialists</h2>
            {loading ? (
              <p>Loading doctors...</p>
            ) : doctors.length === 0 ? (
              <p>No doctors found matching your query.</p>
            ) : (
              <div className="doctors-grid">
                {doctors.map((doc) => (
                  <div key={doc.id} className="doctor-card">
                    <div>
                      <span className="badge">{doc.specialization}</span>
                      <h3 className="doctor-name">{doc.name}</h3>
                      <div className="doctor-facility">
                        <Hospital size={16} color="var(--primary)" />
                        <span>{doc.facility || 'Vijayawada Healthcare Facility'}</span>
                      </div>
                      <div className="doctor-facility">
                        <Phone size={14} />
                        <span>{doc.phone}</span>
                      </div>
                    </div>
                    <div className="doctor-footer">
                      <div>
                        <span style={{ fontSize: '0.8rem', color: 'var(--text-muted)', display: 'block' }}>Fee</span>
                        <span className="doctor-fee">₹{doc.consultationFee}</span>
                      </div>
                      <button 
                        className="btn btn-primary btn-sm"
                        onClick={() => openBookingModal(doc)}
                      >
                        Book Slot
                      </button>
                    </div>
                  </div>
                ))}
              </div>
            )}
          </div>
        )}

        {/* APPOINTMENTS TAB */}
        {activeTab === 'appointments' && (
          <div>
            <h2 style={{ marginBottom: '1.5rem' }}>My Appointments</h2>
            <div className="table-container">
              <table>
                <thead>
                  <tr>
                    <th>Appt ID</th>
                    <th>Doctor ID</th>
                    <th>Date</th>
                    <th>Time</th>
                    <th>Reason</th>
                    <th>Status</th>
                  </tr>
                </thead>
                <tbody>
                  {appointments.length === 0 ? (
                    <tr>
                      <td colSpan="6" style={{ textAlign: 'center', padding: '2rem' }}>
                        No appointments found. Book your first appointment today!
                      </td>
                    </tr>
                  ) : (
                    appointments.map((apt) => (
                      <tr key={apt.id}>
                        <td>#{apt.id}</td>
                        <td>Doctor #{apt.doctorId}</td>
                        <td>{apt.appointmentDate}</td>
                        <td>{apt.startTime || apt.appointmentTime}</td>
                        <td>{apt.reason || 'General Consultation'}</td>
                        <td>
                          <span className={`status-pill status-${apt.status}`}>
                            {apt.status}
                          </span>
                        </td>
                      </tr>
                    ))
                  )}
                </tbody>
              </table>
            </div>
          </div>
        )}

        {/* BILLING TAB */}
        {activeTab === 'billing' && (
          <div>
            <h2 style={{ marginBottom: '1.5rem' }}>Invoices & Payments</h2>
            <div className="table-container">
              <table>
                <thead>
                  <tr>
                    <th>Bill ID</th>
                    <th>Appt ID</th>
                    <th>Doctor ID</th>
                    <th>Consultation Fee</th>
                    <th>Total Amount</th>
                    <th>Status</th>
                    <th>Action</th>
                  </tr>
                </thead>
                <tbody>
                  {bills.length === 0 ? (
                    <tr>
                      <td colSpan="7" style={{ textAlign: 'center', padding: '2rem' }}>
                        No billing records found.
                      </td>
                    </tr>
                  ) : (
                    bills.map((bill) => (
                      <tr key={bill.id}>
                        <td>#{bill.id}</td>
                        <td>#{bill.appointmentId}</td>
                        <td>Doctor #{bill.doctorId}</td>
                        <td>₹{bill.consultationFee}</td>
                        <td style={{ fontWeight: 700, color: '#047857' }}>₹{bill.totalAmount}</td>
                        <td>
                          <span className={`status-pill status-${bill.paymentStatus}`}>
                            {bill.paymentStatus}
                          </span>
                        </td>
                        <td>
                          {bill.paymentStatus === 'PENDING' ? (
                            <button 
                              className="btn btn-primary btn-sm"
                              onClick={() => handlePayBill(bill.id)}
                            >
                              <CreditCard size={14} /> Pay UPI
                            </button>
                          ) : (
                            <span style={{ color: 'var(--success)', fontWeight: 600, fontSize: '0.85rem' }}>
                              ✓ Paid
                            </span>
                          )}
                        </td>
                      </tr>
                    ))
                  )}
                </tbody>
              </table>
            </div>
          </div>
        )}
      </main>

      {/* BOOKING MODAL */}
      {selectedDoctor && (
        <div className="modal-overlay">
          <div className="modal-content">
            <div className="modal-header">
              <h3 style={{ fontSize: '1.25rem' }}>Book Appointment</h3>
              <button className="btn btn-outline btn-sm" onClick={() => setSelectedDoctor(null)}>✕</button>
            </div>
            
            <p style={{ color: 'var(--text-muted)', marginBottom: '1rem' }}>
              Booking with <strong>{selectedDoctor.name}</strong> ({selectedDoctor.specialization}) at {selectedDoctor.facility}.
            </p>

            <div style={{ marginBottom: '1rem' }}>
              <label style={{ display: 'block', fontSize: '0.9rem', marginBottom: '0.4rem', fontWeight: 600 }}>
                Select Date:
              </label>
              <input 
                type="date" 
                className="input-field" 
                style={{ width: '100%' }}
                value={bookingDate}
                onChange={(e) => {
                  setBookingDate(e.target.value);
                  fetchSlots(selectedDoctor.id, e.target.value);
                }}
              />
            </div>

            <div style={{ marginBottom: '1rem' }}>
              <label style={{ display: 'block', fontSize: '0.9rem', marginBottom: '0.4rem', fontWeight: 600 }}>
                Available Time Slots:
              </label>
              {availableSlots.length === 0 ? (
                <p style={{ fontSize: '0.85rem', color: 'var(--danger)' }}>
                  No available slots on this date. Please pick another date.
                </p>
              ) : (
                <div className="slots-grid">
                  {availableSlots.map((slot) => (
                    <div 
                      key={slot.id || slot.startTime} 
                      className={`slot-chip ${selectedSlot === slot.startTime ? 'selected' : ''}`}
                      onClick={() => setSelectedSlot(slot.startTime)}
                    >
                      {slot.startTime}
                    </div>
                  ))}
                </div>
              )}
            </div>

            <div style={{ marginBottom: '1.5rem' }}>
              <label style={{ display: 'block', fontSize: '0.9rem', marginBottom: '0.4rem', fontWeight: 600 }}>
                Reason for Visit:
              </label>
              <input 
                type="text" 
                className="input-field" 
                style={{ width: '100%' }}
                placeholder="e.g. Chest pain, Routine checkup"
                value={reason}
                onChange={(e) => setReason(e.target.value)}
              />
            </div>

            <button 
              className="btn btn-primary" 
              style={{ width: '100%' }}
              onClick={handleBookAppointment}
            >
              Confirm Appointment (₹{selectedDoctor.consultationFee})
            </button>
          </div>
        </div>
      )}

      {/* AUTH MODAL */}
      {showAuthModal && (
        <div className="modal-overlay">
          <div className="modal-content">
            <div className="modal-header">
              <h3>{authMode === 'login' ? 'Sign In' : 'Create Account'}</h3>
              <button className="btn btn-outline btn-sm" onClick={() => setShowAuthModal(false)}>✕</button>
            </div>

            <form onSubmit={handleAuth}>
              {authMode === 'register' && (
                <div style={{ marginBottom: '1rem' }}>
                  <label style={{ display: 'block', fontSize: '0.85rem', marginBottom: '0.3rem' }}>Full Name</label>
                  <input 
                    type="text" 
                    className="input-field" 
                    style={{ width: '100%' }}
                    required
                    value={authForm.name}
                    onChange={(e) => setAuthForm({ ...authForm, name: e.target.value })}
                  />
                </div>
              )}

              <div style={{ marginBottom: '1rem' }}>
                <label style={{ display: 'block', fontSize: '0.85rem', marginBottom: '0.3rem' }}>Email Address</label>
                <input 
                  type="email" 
                  className="input-field" 
                  style={{ width: '100%' }}
                  required
                  value={authForm.email}
                  onChange={(e) => setAuthForm({ ...authForm, email: e.target.value })}
                />
              </div>

              <div style={{ marginBottom: '1.5rem' }}>
                <label style={{ display: 'block', fontSize: '0.85rem', marginBottom: '0.3rem' }}>Password</label>
                <input 
                  type="password" 
                  className="input-field" 
                  style={{ width: '100%' }}
                  required
                  value={authForm.password}
                  onChange={(e) => setAuthForm({ ...authForm, password: e.target.value })}
                />
              </div>

              <button type="submit" className="btn btn-primary" style={{ width: '100%', marginBottom: '1rem' }}>
                {authMode === 'login' ? 'Login' : 'Register'}
              </button>

              <div style={{ textAlign: 'center', fontSize: '0.85rem' }}>
                {authMode === 'login' ? (
                  <span>
                    Don't have an account?{' '}
                    <a href="#register" style={{ color: 'var(--primary)', fontWeight: 600 }} onClick={() => setAuthMode('register')}>
                      Register here
                    </a>
                  </span>
                ) : (
                  <span>
                    Already have an account?{' '}
                    <a href="#login" style={{ color: 'var(--primary)', fontWeight: 600 }} onClick={() => setAuthMode('login')}>
                      Login here
                    </a>
                  </span>
                )}
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}
