import React, { useState, useEffect } from 'react';
import { accountAPI, transactionAPI } from '../services/api';
import '../modern.css';

export const UserDashboard = ({ onLogout }) => {
  const [activePage, setActivePage] = useState('balance');
  const [accounts, setAccounts] = useState([]);
  const [transactions, setTransactions] = useState([]);
  const [loading, setLoading] = useState(false);
  const [notification, setNotification] = useState(null);
  const [transferData, setTransferData] = useState({ fromAccount: '', toAccount: '', amount: '', note: '' });
  const username = localStorage.getItem('username');

  useEffect(() => {
    loadAccounts();
  }, []);

  useEffect(() => {
    if (activePage === 'history') {
      loadTransactions();
    }
  }, [activePage]);

  const loadAccounts = async () => {
    setLoading(true);
    try {
      const data = await accountAPI.getMyAccounts();
      setAccounts(data);
    } catch (error) {
      showNotification(error.message, 'danger');
    } finally {
      setLoading(false);
    }
  };

  const loadTransactions = async () => {
    setLoading(true);
    try {
      const data = await transactionAPI.getMyTransactions();
      setTransactions(data);
    } catch (error) {
      showNotification(error.message, 'danger');
    } finally {
      setLoading(false);
    }
  };

  const handleTransfer = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      await transactionAPI.transfer(
        transferData.fromAccount,
        transferData.toAccount,
        parseFloat(transferData.amount),
        transferData.note || 'Transfer'
      );
      showNotification('Transfer successful!', 'success');
      setTransferData({ fromAccount: '', toAccount: '', amount: '', note: '' });
      loadAccounts();
    } catch (error) {
      showNotification(error.message, 'danger');
    } finally {
      setLoading(false);
    }
  };

  const showNotification = (message, type) => {
    setNotification({ message, type });
    setTimeout(() => setNotification(null), 5000);
  };

  const totalBalance = accounts.reduce((sum, acc) => sum + parseFloat(acc.balance || 0), 0);

  return (
    <div className="app-container">
      <div className="dashboard">
        {/* Sidebar */}
        <div className="sidebar">
          <div className="sidebar-header">
            <h2>🏦 Om Bank</h2>
          </div>

          <div className="user-info">
            <div className="user-avatar">{username.charAt(0).toUpperCase()}</div>
            <div className="user-details">
              <h3>{username}</h3>
              <span className="user-badge">💳 Customer</span>
            </div>
          </div>

          <div className="nav-menu">
            <div
              className={`nav-item ${activePage === 'balance' ? 'active' : ''}`}
              onClick={() => setActivePage('balance')}
            >
              <span className="nav-icon">💰</span>
              <span>My Balance</span>
            </div>

            <div
              className={`nav-item ${activePage === 'transfer' ? 'active' : ''}`}
              onClick={() => setActivePage('transfer')}
            >
              <span className="nav-icon">↔️</span>
              <span>Transfer Funds</span>
            </div>

            <div
              className={`nav-item ${activePage === 'history' ? 'active' : ''}`}
              onClick={() => setActivePage('history')}
            >
              <span className="nav-icon">📜</span>
              <span>Transaction History</span>
            </div>
          </div>

          <button className="logout-btn" onClick={onLogout}>
            🚪 Logout
          </button>
        </div>

        {/* Main Content */}
        <div className="main-content">
          {notification && (
            <div className={`alert alert-${notification.type}`}>
              {notification.type === 'success' ? '✅' : '⚠️'} {notification.message}
            </div>
          )}

          {/* My Balance */}
          {activePage === 'balance' && (
            <div>
              <div className="content-header">
                <h1>My Account Balance</h1>
                <p>View all your accounts and balances</p>
              </div>

              <div className="stats-grid">
                <div className="stat-card">
                  <div className="stat-label">Total Balance</div>
                  <div className="stat-value animate-count">${totalBalance.toFixed(2)}</div>
                </div>

                <div className="stat-card">
                  <div className="stat-label">Total Accounts</div>
                  <div className="stat-value animate-count">{accounts.length}</div>
                </div>
              </div>

              {loading ? (
                <div className="loading">
                  <div className="spinner"></div>
                </div>
              ) : accounts.length === 0 ? (
                <div className="card">
                  <h3>No Accounts Yet</h3>
                  <p style={{ color: 'var(--gray-light)', marginTop: '8px' }}>
                    Contact your bank admin to create an account for you.
                  </p>
                </div>
              ) : (
                <div className="card">
                  <div className="card-header">
                    <h2 className="card-title">My Accounts</h2>
                  </div>
                  <div className="table-container">
                    <table className="table">
                      <thead>
                        <tr>
                          <th>Account Number</th>
                          <th>Balance</th>
                          <th>Status</th>
                        </tr>
                      </thead>
                      <tbody>
                        {accounts.map((account) => (
                          <tr key={account.accountNumber}>
                            <td>
                              <strong>#{account.accountNumber}</strong>
                            </td>
                            <td>
                              <span style={{ fontSize: '18px', fontWeight: '600' }}>
                                ${parseFloat(account.balance).toFixed(2)}
                              </span>
                            </td>
                            <td>
                              <span className="badge badge-success">Active</span>
                            </td>
                          </tr>
                        ))}
                      </tbody>
                    </table>
                  </div>
                </div>
              )}
            </div>
          )}

          {/* Transfer Funds */}
          {activePage === 'transfer' && (
            <div>
              <div className="content-header">
                <h1>Transfer Funds</h1>
                <p>Send money to another account</p>
              </div>

              <div className="form-card">
                <form onSubmit={handleTransfer}>
                  <div className="form-group">
                    <label>From Account</label>
                    <select
                      className="form-input"
                      value={transferData.fromAccount}
                      onChange={(e) => setTransferData({ ...transferData, fromAccount: e.target.value })}
                      required
                    >
                      <option value="">Select your account</option>
                      {accounts.map((acc) => (
                        <option key={acc.accountNumber} value={acc.accountNumber}>
                          #{acc.accountNumber} - ${parseFloat(acc.balance).toFixed(2)}
                        </option>
                      ))}
                    </select>
                  </div>

                  <div className="form-group">
                    <label>To Account Number</label>
                    <input
                      type="text"
                      className="form-input"
                      value={transferData.toAccount}
                      onChange={(e) => setTransferData({ ...transferData, toAccount: e.target.value })}
                      placeholder="Enter recipient account number"
                      required
                    />
                  </div>

                  <div className="form-group">
                    <label>Amount</label>
                    <input
                      type="number"
                      className="form-input"
                      value={transferData.amount}
                      onChange={(e) => setTransferData({ ...transferData, amount: e.target.value })}
                      placeholder="0.00"
                      min="0.01"
                      step="0.01"
                      required
                    />
                  </div>

                  <div className="form-group">
                    <label>Note (Optional)</label>
                    <input
                      type="text"
                      className="form-input"
                      value={transferData.note}
                      onChange={(e) => setTransferData({ ...transferData, note: e.target.value })}
                      placeholder="Add a note for this transfer"
                    />
                  </div>

                  <button type="submit" className="btn btn-primary" disabled={loading}>
                    {loading ? 'Processing...' : '↔️ Transfer Now'}
                  </button>
                </form>
              </div>
            </div>
          )}

          {/* Transaction History */}
          {activePage === 'history' && (
            <div>
              <div className="content-header">
                <h1>Transaction History</h1>
                <p>View all your past transactions</p>
              </div>

              {loading ? (
                <div className="loading">
                  <div className="spinner"></div>
                </div>
              ) : transactions.length === 0 ? (
                <div className="card">
                  <h3>No Transactions Yet</h3>
                  <p style={{ color: 'var(--gray-light)', marginTop: '8px' }}>
                    Your transaction history will appear here.
                  </p>
                </div>
              ) : (
                <div className="card">
                  <div className="table-container">
                    <table className="table">
                      <thead>
                        <tr>
                          <th>Date</th>
                          <th>Type</th>
                          <th>Account</th>
                          <th>Amount</th>
                          <th>Note</th>
                        </tr>
                      </thead>
                      <tbody>
                        {transactions.map((txn) => (
                          <tr key={txn.id}>
                            <td>{new Date(txn.timestamp).toLocaleString()}</td>
                            <td>
                              <span className={`badge ${txn.type === 'CREDIT' ? 'badge-success' : 'badge-danger'}`}>
                                {txn.type === 'CREDIT' ? '⬇️ Credit' : '⬆️ Debit'}
                              </span>
                            </td>
                            <td>#{txn.account?.accountNumber}</td>
                            <td>
                              <span style={{ 
                                color: txn.type === 'CREDIT' ? 'var(--secondary)' : 'var(--danger)',
                                fontWeight: '600'
                              }}>
                                {txn.type === 'CREDIT' ? '+' : '-'}${parseFloat(txn.amount).toFixed(2)}
                              </span>
                            </td>
                            <td style={{ color: 'var(--gray-light)' }}>{txn.note}</td>
                          </tr>
                        ))}
                      </tbody>
                    </table>
                  </div>
                </div>
              )}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};
