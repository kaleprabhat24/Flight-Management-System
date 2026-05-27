import { useState } from "react";
import AddFlight from "./components/AddFlight";
import FlightList from "./components/FlightList";
import "./App.css";

function App() {
  const [reload, setReload] = useState(false);

  const refresh = () => {
    setReload(!reload);
  };

  return (
    <div className="container">
      <div className="row mb-4">
        <div className="col-md-12">
          <h1 className="text-center mt-3">Flight Management System</h1>
        </div>
      </div>

      <div className="row">
        <div className="col-md-12">
          <AddFlight refresh={refresh} />
        </div>
      </div>

      <div className="row mt-4">
        <div className="col-md-12">
          <FlightList reload={reload} />
        </div>
      </div>
    </div>
  );
}

export default App;
