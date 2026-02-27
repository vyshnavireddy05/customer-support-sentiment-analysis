import { useState, useRef } from "react";
import axios from "axios";
import { Pie } from "react-chartjs-2";
import { Chart as ChartJS, ArcElement, Tooltip, Legend } from "chart.js";
import jsPDF from "jspdf";
import html2canvas from "html2canvas";

ChartJS.register(ArcElement, Tooltip, Legend);

export default function BulkUpload() {

  const [analytics, setAnalytics] = useState(null);
  const [loading, setLoading] = useState(false);
  const reportRef = useRef(null);

  const handleFileUpload = async (e) => {
    const file = e.target.files[0];
    if (!file) return;

    setLoading(true);

    const text = await file.text();
    const lines = text.split("\n").filter(line => line.trim() !== "");
    const payload = lines.map(line => ({ message: line }));

    try {
      const response = await axios.post(
        "http://localhost:8080/api/bulk/analyze",
        payload
      );
      setAnalytics(response.data);
    } catch (error) {
      console.error("Bulk upload error:", error);
    } finally {
      setLoading(false);
    }
  };

  const pieData = analytics && {
    labels: ["Positive", "Negative", "Neutral"],
    datasets: [
      {
        data: [
          analytics.positiveCount,
          analytics.negativeCount,
          analytics.neutralCount,
        ],
        backgroundColor: ["#2ecc71", "#e74c3c", "#95a5a6"],
      },
    ],
  };

  const downloadPDF = async () => {
    const canvas = await html2canvas(reportRef.current);
    const imgData = canvas.toDataURL("image/png");

    const pdf = new jsPDF("p", "mm", "a4");
    const imgWidth = 190;
    const imgHeight = (canvas.height * imgWidth) / canvas.width;

    pdf.addImage(imgData, "PNG", 10, 10, imgWidth, imgHeight);
    pdf.save("Customer_Analytics_Report.pdf");
  };

  return (
    <div style={{
      minHeight: "100vh",
      background: "linear-gradient(135deg, #141e30, #243b55)",
      padding: "50px 20px",
      fontFamily: "Arial, sans-serif"
    }}>

      <h1 style={{ textAlign: "center", color: "#4fc3f7", marginBottom: "40px" }}>
        Customer Experience Intelligence Dashboard
      </h1>

      {/* Upload Card */}
      <div style={{
        maxWidth: "700px",
        margin: "0 auto 40px auto",
        padding: "40px",
        borderRadius: "15px",
        background: "rgba(255,255,255,0.05)",
        backdropFilter: "blur(10px)",
        textAlign: "center"
      }}>
        <h2 style={{ marginBottom: "15px", color: "#f1c40f" }}>
          Upload Customer Feedback CSV
        </h2>

        <label
          htmlFor="fileUpload"
          style={{
            display: "inline-block",
            backgroundColor: "#3498db",
            color: "#fff",
            padding: "15px 35px",
            borderRadius: "8px",
            fontWeight: "bold",
            cursor: "pointer"
          }}
        >
          📄 Choose CSV File
        </label>

        <input
          id="fileUpload"
          type="file"
          accept=".csv"
          onChange={handleFileUpload}
          style={{ display: "none" }}
        />

        {loading && (
          <p style={{ marginTop: "20px", color: "#f1c40f" }}>
            Processing file...
          </p>
        )}
      </div>

      {/* Analytics Section */}
      {analytics && (
        <div ref={reportRef} style={{ maxWidth: "1100px", margin: "0 auto", color: "#ecf0f1" }}>

          {/* Metric Cards */}
          <div style={{
            display: "flex",
            gap: "20px",
            marginBottom: "40px"
          }}>
            {[
              { label: "Total Messages", value: analytics.totalMessages, color: "#3498db" },
              { label: "Positive", value: analytics.positiveCount, color: "#2ecc71" },
              { label: "Negative", value: analytics.negativeCount, color: "#e74c3c" },
              { label: "Neutral", value: analytics.neutralCount, color: "#95a5a6" }
            ].map((card, i) => (
              <div
                key={i}
                style={{
                  flex: 1,
                  padding: "25px",
                  borderRadius: "12px",
                  background: "rgba(255,255,255,0.07)",
                  textAlign: "center",
                  transition: "0.3s"
                }}
                onMouseEnter={e => e.currentTarget.style.transform = "translateY(-6px)"}
                onMouseLeave={e => e.currentTarget.style.transform = "translateY(0px)"}
              >
                <h4 style={{ color: card.color }}>{card.label}</h4>
                <h2 style={{ marginTop: "10px" }}>{card.value}</h2>
              </div>
            ))}
          </div>

          {/* Pie Chart */}
          <div style={{ width: "400px", margin: "0 auto 40px auto" }}>
            <Pie data={pieData} />
          </div>

          {/* Drivers Section */}
          <div style={{ display: "flex", gap: "40px", marginBottom: "40px" }}>

            {/* Negative Drivers */}
            <div style={{ flex: 1, background: "rgba(255,255,255,0.05)", padding: "20px", borderRadius: "10px" }}>
              <h3 style={{ color: "#e74c3c" }}>Top Negative Drivers</h3>
              <table style={{ width: "100%", marginTop: "15px" }}>
                <tbody>
                  {Object.entries(analytics.negativeKeywordFrequency || {})
                    .slice(0,5)
                    .map(([word, count], i) => (
                      <tr key={i}>
                        <td>{word}</td>
                        <td style={{ textAlign: "right" }}>{count}</td>
                      </tr>
                  ))}
                </tbody>
              </table>
            </div>

            {/* Positive Drivers */}
            <div style={{ flex: 1, background: "rgba(255,255,255,0.05)", padding: "20px", borderRadius: "10px" }}>
              <h3 style={{ color: "#2ecc71" }}>Top Positive Drivers</h3>
              <table style={{ width: "100%", marginTop: "15px" }}>
                <tbody>
                  {Object.entries(analytics.positiveKeywordFrequency || {})
                    .slice(0,5)
                    .map(([word, count], i) => (
                      <tr key={i}>
                        <td>{word}</td>
                        <td style={{ textAlign: "right" }}>{count}</td>
                      </tr>
                  ))}
                </tbody>
              </table>
            </div>

          </div>

          {/* Recommendations */}
          <div style={{
            padding: "25px",
            background: "rgba(255,255,255,0.07)",
            borderRadius: "12px",
            marginBottom: "30px"
          }}>
            <h3 style={{ color: "#f1c40f" }}>AI Recommendations</h3>
            <ul>
              {analytics.recommendations.map((rec, i) => (
                <li key={i}>{rec}</li>
              ))}
            </ul>
          </div>

          {/* PDF Button */}
          <div style={{ textAlign: "center" }}>
            <button
              onClick={downloadPDF}
              style={{
                padding: "12px 25px",
                backgroundColor: "#27ae60",
                color: "white",
                border: "none",
                borderRadius: "6px",
                cursor: "pointer",
                fontSize: "16px"
              }}
            >
              📄 Download Executive Report
            </button>
          </div>

        </div>
      )}

    </div>
  );
}