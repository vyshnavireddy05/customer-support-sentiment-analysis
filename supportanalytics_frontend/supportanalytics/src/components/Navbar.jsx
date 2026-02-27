import React from "react";
import { Link, useLocation } from "react-router-dom";
import "../styles/Navbar.css";

const Navbar = () => {
  const location = useLocation();

  return (
    <nav className="navbar">
      <div className="nav-left">
        <h2 className="logo">Sentiment Analyzer in Customer Support Chats</h2>
      </div>

      <div className="nav-right">
        <Link
          to="/"
          className={`nav-link ${location.pathname === "/" ? "active" : ""}`}
        >
          Analyze
        </Link>

        <Link
          to="/dashboard"
          className={`nav-link ${
            location.pathname === "/dashboard" ? "active" : ""
          }`}
        >
          Dashboard
        </Link>

        <Link
          to="/upload"
          className={`nav-link ${
            location.pathname === "/upload" ? "active" : ""
          }`}
        >
          Bulk Upload
        </Link>
      </div>
    </nav>
  );
};

export default Navbar;