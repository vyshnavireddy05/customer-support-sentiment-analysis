import React, { useEffect, useState } from "react";
import axios from "axios";
import {
  PieChart,
  Pie,
  Cell,
  Tooltip,
  BarChart,
  Bar,
  XAxis,
  YAxis,
  CartesianGrid,
  LineChart,
  Line,
  ResponsiveContainer,
  Legend,
} from "recharts";

const Dashboard = () => {
  const [stats, setStats] = useState(null);
  const [startDate, setStartDate] = useState("");
  const [endDate, setEndDate] = useState("");

  const fetchStats = () => {
    axios
      .get("http://localhost:8080/api/chat/stats", {
        params: { startDate, endDate },
      })
      .then((res) => setStats(res.data))
      .catch((err) => console.error(err));
  };

  useEffect(() => {
    fetchStats();
    console.log("Fetched stats:", stats);
  }, []);

  if (!stats) {
  return (
    <div style={{
      height: "100vh",
      display: "flex",
      justifyContent: "center",
      alignItems: "center",
      color: "#fff"
    }}>
      <h2>Loading Analytics...</h2>
    </div>
  );
}

  const sentimentData = [
    { name: "Positive", value: stats.positiveCount },
    { name: "Negative", value: stats.negativeCount },
    { name: "Neutral", value: stats.neutralCount },
  ];

  const moodData = Object.entries(stats.moodCounts || {}).map(([k, v]) => ({
    name: k,
    value: v,
  }));

  const trendData = Object.keys(stats.positiveTrend || {})
    .sort()
    .map((date) => ({
      date,
      positive: stats.positiveTrend[date] || 0,
      negative: stats.negativeTrend[date] || 0,
    }));

  const COLORS = ["#22c55e", "#ef4444", "#64748b"];
    const kpiCard = (color) => ({
  flex: 1,
  padding: "20px",
  borderRadius: "12px",
  background: `linear-gradient(135deg, ${color}, #1e293b)`,
});
  return (
    <div
      style={{
        display: "flex",
        height: "100vh",
        background: "#0f172a",
        color: "#fff",
      }}
    >
      {/* Sidebar */}
      <div
        style={{
          width: "250px",
          background: "#111827",
          padding: "20px",
        }}
      >
        <h2 style={{ marginBottom: "30px" }}>📊 Admin Panel</h2>
        <p>Dashboard</p>
        <p>Analytics</p>
        <p>Reports</p>
      </div>

      {/* Main Content */}
      <div style={{ flex: 1, padding: "30px", overflowY: "auto" }}>
        <h1 style={{ marginBottom: "20px" }}>Support Analytics</h1>

        {/* Date Filter */}
        <div style={{ display: "flex", gap: "15px", marginBottom: "20px" }}>
          <input
            type="date"
            value={startDate}
            onChange={(e) => setStartDate(e.target.value)}
            style={inputStyle}
          />
          <input
            type="date"
            value={endDate}
            onChange={(e) => setEndDate(e.target.value)}
            style={inputStyle}
          />
          <button onClick={fetchStats} style={buttonStyle}>
            Apply Filter
          </button>
        </div>

        {/* KPI Cards */}
        <div style={kpiContainer}>
          <div style={kpiCard("#22c55e")}>
            <h3>Positive</h3>
            <h2>{stats.positiveCount}</h2>
          </div>
          <div style={kpiCard("#ef4444")}>
            <h3>Negative</h3>
            <h2>{stats.negativeCount}</h2>
          </div>
          <div style={kpiCard("#64748b")}>
            <h3>Neutral</h3>
            <h2>{stats.neutralCount}</h2>
          </div>
        </div>

        {/* Charts */}
        <div style={chartGrid}>
          {/* Pie */}
          <div style={chartCard}>
            <h3>Sentiment Distribution</h3>
            <ResponsiveContainer width="100%" height={300}>
              <PieChart>
                <Pie data={sentimentData} dataKey="value" outerRadius={100}>
                  {sentimentData.map((entry, index) => (
                    <Cell key={index} fill={COLORS[index]} />
                  ))}
                </Pie>
                <Tooltip />
                <Legend />
              </PieChart>
            </ResponsiveContainer>
          </div>

          {/* Bar */}
          <div style={chartCard}>
            <h3>Mood Distribution</h3>
            <ResponsiveContainer width="100%" height={300}>
              <BarChart data={moodData}>
                <CartesianGrid stroke="#334155" />
                <XAxis dataKey="name" stroke="#cbd5e1" />
                <YAxis stroke="#cbd5e1" />
                <Tooltip />
                <Bar dataKey="value" fill="#3b82f6" radius={[6, 6, 0, 0]} />
              </BarChart>
            </ResponsiveContainer>
          </div>

          {/* Line */}
          <div style={{ ...chartCard, gridColumn: "span 2" }}>
            <h3>Positive vs Negative Trend</h3>
            <ResponsiveContainer width="100%" height={350}>
              <LineChart data={trendData}>
                <CartesianGrid stroke="#334155" />
                <XAxis dataKey="date" stroke="#cbd5e1" />
                <YAxis stroke="#cbd5e1" />
                <Tooltip />
                <Legend />
                <Line
                  type="monotone"
                  dataKey="positive"
                  stroke="#22c55e"
                  strokeWidth={3}
                  animationDuration={800}
                />
                <Line
                  type="monotone"
                  dataKey="negative"
                  stroke="#ef4444"
                  strokeWidth={3}
                  animationDuration={800}
                />
              </LineChart>
            </ResponsiveContainer>
          </div>
        </div>
      </div>
    </div>
  );
};

/* STYLES */
const inputStyle = {
  padding: "8px",
  background: "#1e293b",
  border: "1px solid #334155",
  color: "#fff",
  borderRadius: "6px",
};

const buttonStyle = {
  padding: "8px 15px",
  background: "#3b82f6",
  border: "none",
  color: "#fff",
  borderRadius: "6px",
  cursor: "pointer",
};

const kpiContainer = {
  display: "flex",
  gap: "20px",
  marginBottom: "30px",
};

const kpiCard = (color) => ({
  flex: 1,
  background: "#1e293b",
  padding: "20px",
  borderLeft: `5px solid ${color}`,
  borderRadius: "10px",
});

const chartGrid = {
  display: "grid",
  gridTemplateColumns: "repeat(auto-fit,minmax(400px,1fr))",
  gap: "25px",
};

const chartCard = {
  background: "#1e293b",
  padding: "20px",
  borderRadius: "10px",
};

export default Dashboard;
