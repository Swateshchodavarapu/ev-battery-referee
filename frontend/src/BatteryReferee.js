import React, { useState } from 'react';
import axios from 'axios';
import './BatteryReferee.css';

const BatteryReferee = () => {
  const [recommendation, setRecommendation] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const handleCriteriaClick = async (criteria) => {
    setLoading(true);
    setError('');
    
    try {
      const response = await axios.get(`/api/referee/compareOptions?criteria=${criteria}`);
      setRecommendation(response.data);
    } catch (err) {
      setError('Failed to get recommendation. Make sure the backend is running.');
      console.error('Error:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="battery-referee">
      <div className="container">
        <h1 className="title">⚡ EV Battery Referee</h1>
        <p className="subtitle">Find the perfect battery for your electric vehicle</p>
        
        <div className="button-group">
          <button 
            className="criteria-btn high-range"
            onClick={() => handleCriteriaClick('Range')}
            disabled={loading}
          >
            🚗 High Range
          </button>
          
          <button 
            className="criteria-btn long-life"
            onClick={() => handleCriteriaClick('Life')}
            disabled={loading}
          >
            🔋 Long Life
          </button>
          
          <button 
            className="criteria-btn low-budget"
            onClick={() => handleCriteriaClick('Budget')}
            disabled={loading}
          >
            💰 Low Budget
          </button>
        </div>

        {loading && (
          <div className="loading">
            <div className="spinner"></div>
            <p>Analyzing battery options...</p>
          </div>
        )}

        {error && (
          <div className="error-card">
            <p>{error}</p>
          </div>
        )}

        {recommendation && !loading && (
          <div className="recommendation-card">
            <h3>🎯 Recommendation</h3>
            <p className="recommendation-text">{recommendation}</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default BatteryReferee;