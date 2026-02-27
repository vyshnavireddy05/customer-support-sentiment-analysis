import React from "react";
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import Navbar from "./components/Navbar";
import Dashboard from "./components/Dashboard";
import ChatAnalyzer from "./components/ChatAnalyzer";
import BulkUpload from "./components/BulkUpload";
import "./App.css";

function App() {
  return (
    <Router>
      <div className="app-container">
        <Navbar />

        <Routes>
          <Route path="/" element={<ChatAnalyzer />} />
          <Route path="/dashboard" element={<Dashboard />} />
          <Route path="/upload" element={<BulkUpload />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;