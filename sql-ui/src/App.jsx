import { useState } from "react";
import "./App.css";

function App() {

  const [prompt, setPrompt] = useState("");
  const [result, setResult] = useState("");

  const generateSql = async () => {

    const response = await fetch("http://localhost:8080/api/generate", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        prompt: prompt,
      }),
    });

    const data = await response.text();

    setResult(data);
  };

  return (
    <div className="container">

      <h1>AI SQL Generator</h1>

      <textarea
        placeholder="Enter your query..."
        value={prompt}
        onChange={(e) => setPrompt(e.target.value)}
      />

      <button onClick={generateSql}>
        Generate SQL
      </button>

      <div className="result">
        {result}
      </div>

    </div>
  );
}

export default App;