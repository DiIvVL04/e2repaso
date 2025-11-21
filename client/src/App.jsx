

import React from "react";
import "bootstrap/dist/css/bootstrap.min.css";

function App() {
  const handleClick = async () => {
    try {
      const res = await fetch("http://localhost:8082/api/button");
      const data = await res.json();
      console.log(data.message || "funcionando");
    } catch (err) {
      console.error("Error calling backend:", err);
    }
  };

  return (
    <div className="container mt-5">
      <button className="btn btn-primary" onClick={handleClick}>
        Presionar
      </button>
    </div>
  );
}

export default App;
