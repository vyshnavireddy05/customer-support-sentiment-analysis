import React, { useState } from "react";
import axios from "axios";

const ChatAnalyzer = () => {
  const [message, setMessage] = useState("");
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);

  const analyzeMessage = async () => {
    if (!message.trim()) return;

    setLoading(true);

    try {
      const response = await axios.post(
        "http://localhost:8080/api/chat/analyze",
        { message }
      );
      setResult(response.data);
    } catch (error) {
      console.error(error);
    }

    setLoading(false);
  };

  return (
    <div style={pageStyle}>
      <div style={cardStyle}>
        <h1 style={titleStyle}>💬 Sentiment Analyzer</h1>

        <textarea
          placeholder="Enter customer message..."
          value={message}
          onChange={(e) => setMessage(e.target.value)}
          style={textareaStyle}
        />

        <button onClick={analyzeMessage} style={buttonStyle}>
          {loading ? "Analyzing..." : "Analyze Message"}
        </button>

        {result && (
          <div style={resultCard}>
            <h3>Analysis Result</h3>

            <div style={badgeContainer}>
              <span style={sentimentBadge(result.sentiment)}>
                {result.sentiment}
              </span>

              <span style={moodBadge(result.mood)}>
                {result.mood}
              </span>
            </div>

            <p><strong>Polarity:</strong> {result.polarity}</p>

            {result.riskLevel === "HIGH" && (
              <div style={riskBox}>
                🚨 High Risk Message — Escalation Recommended
              </div>
            )}
          </div>
        )}
      </div>
    </div>
  );
};

/* STYLES */

const pageStyle = {
  display: "flex",
  justifyContent: "center",
  alignItems: "center",
  height: "90vh",
  background: "linear-gradient(135deg, #0f172a, #1e293b)",
  color: "#fff"
};

const cardStyle = {
  width: "500px",
  background: "#111827",
  padding: "30px",
  borderRadius: "15px",
  boxShadow: "0 15px 40px rgba(0,0,0,0.4)",
  textAlign: "center"
};

const titleStyle = {
  marginBottom: "20px"
};

const textareaStyle = {
  width: "100%",
  height: "120px",
  padding: "12px",
  borderRadius: "8px",
  border: "1px solid #334155",
  background: "#1e293b",
  color: "#fff",
  marginBottom: "15px",
  fontSize: "14px"
};

const buttonStyle = {
  width: "100%",
  padding: "12px",
  background: "#3b82f6",
  border: "none",
  borderRadius: "8px",
  color: "#fff",
  fontWeight: "bold",
  cursor: "pointer",
  transition: "0.3s"
};

const resultCard = {
  marginTop: "20px",
  padding: "20px",
  background: "#1e293b",
  borderRadius: "10px"
};

const badgeContainer = {
  display: "flex",
  justifyContent: "center",
  gap: "15px",
  marginBottom: "10px"
};

const sentimentBadge = (sentiment) => ({
  padding: "6px 12px",
  borderRadius: "20px",
  background:
    sentiment === "positive"
      ? "#22c55e"
      : sentiment === "negative"
      ? "#ef4444"
      : "#64748b",
  color: "#fff"
});

const moodBadge = () => ({
  padding: "6px 12px",
  borderRadius: "20px",
  background: "#6366f1",
  color: "#fff"
});

const riskBox = {
  marginTop: "15px",
  padding: "10px",
  background: "#7f1d1d",
  borderRadius: "8px",
  border: "1px solid red"
};

export default ChatAnalyzer;