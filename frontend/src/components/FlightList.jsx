import { useEffect, useState } from "react";
import FlightService from "../services/FlightService";

function FlightList({ reload }) {
  const [flights, setFlights] = useState([]);
  const [searchType, setSearchType] = useState("all");
  const [carrier, setCarrier] = useState("");
  const [source, setSource] = useState("");
  const [destination, setDestination] = useState("");
  const [minPrice, setMinPrice] = useState("");
  const [maxPrice, setMaxPrice] = useState("");

  const loadFlights = async () => {
    try {
      const response = await FlightService.getAllFlights();
      setFlights(response.data);
    } catch (error) {
      console.log(error);
    }
  };

  useEffect(() => {
    // eslint-disable-next-line react-hooks/set-state-in-effect
    loadFlights();
  }, []);

  useEffect(() => {
    if (reload) {
      // eslint-disable-next-line react-hooks/set-state-in-effect
      loadFlights();
    }
  }, [reload]);

  const deleteFlight = async (code) => {
    try {
      await FlightService.deleteFlight(code);
      loadFlights();
    } catch (error) {
      alert(error.response?.data || "Error deleting flight");
    }
  };

  const searchCarrier = async () => {
    if (!carrier.trim()) {
      alert("Please enter a carrier");
      return;
    }
    try {
      const response = await FlightService.getFlightByCarrier(carrier);
      setFlights(response.data);
    } catch (error) {
      alert(error.response?.data || "Error searching for carrier");
    }
  };

  const searchRoute = async () => {
    if (!source.trim() || !destination.trim()) {
      alert("Please enter both source and destination");
      return;
    }
    try {
      const response = await FlightService.getFlightByRoute(source, destination);
      setFlights(response.data);
    } catch (error) {
      alert(error.response?.data || "Error searching for route");
    }
  };

  const searchPrice = async () => {
    if (!minPrice || !maxPrice) {
      alert("Please enter both minimum and maximum price");
      return;
    }
    try {
      const response = await FlightService.getFlightByPriceRange(minPrice, maxPrice);
      setFlights(response.data);
    } catch (error) {
      alert(error.response?.data || "Error searching by price");
    }
  };

  const handleSearchTypeChange = (e) => {
    setSearchType(e.target.value);
    setCarrier("");
    setSource("");
    setDestination("");
    setMinPrice("");
    setMaxPrice("");
  };

  return (
    <div className="container mt-4">
      <div className="row mb-4">
        <div className="col-md-12">
          <h2 className="mb-3">Flight Search & Management</h2>
          <div className="search-type-selector mb-4">
            <label className="form-label"><strong>Search By:</strong></label>
            <select
              className="form-select form-select-lg"
              value={searchType}
              onChange={handleSearchTypeChange}
            >
              <option value="all">View All Flights</option>
              <option value="carrier">Carrier</option>
              <option value="route">Route</option>
              <option value="price">Price Range</option>
            </select>
          </div>
        </div>
      </div>

      <div className="row mb-4">
        {searchType === "all" && (
          <div className="col-md-12">
            <div className="alert alert-info">
              Showing all available flights
            </div>
          </div>
        )}
        {searchType === "carrier" && (
          <div className="col-md-12">
            <div className="card p-3">
              <h5 className="card-title">Search by Carrier</h5>
            <input
              className="form-control mb-2"
              type="text"
              value={carrier}
              onChange={(e) => setCarrier(e.target.value)}
              placeholder="Enter carrier name"
            />
              <button className="btn btn-primary w-100" onClick={searchCarrier}>
                Search
              </button>
            </div>
          </div>
        )}
        {searchType === "route" && (
          <div className="col-md-12">
            <div className="card p-3">
              <h5 className="card-title">Search by Route</h5>
            <input
              className="form-control mb-2"
              type="text"
              placeholder="Source"
              value={source}
              onChange={(e) => setSource(e.target.value)}
            />
            <input
              className="form-control mb-2"
              type="text"
              placeholder="Destination"
              value={destination}
              onChange={(e) => setDestination(e.target.value)}
            />
              <button className="btn btn-success w-100" onClick={searchRoute}>
                Search Route
              </button>
            </div>
          </div>
        )}
        {searchType === "price" && (
          <div className="col-md-12">
            <div className="card p-3">
              <h5 className="card-title">Search by Price Range</h5>
              <input
                className="form-control mb-2"
                type="number"
                placeholder="Minimum Price (₹)"
                value={minPrice}
                onChange={(e) => setMinPrice(e.target.value)}
              />
              <input
                className="form-control mb-2"
                type="number"
                placeholder="Maximum Price (₹)"
                value={maxPrice}
                onChange={(e) => setMaxPrice(e.target.value)}
              />
              <div className="d-flex gap-2">
                <button className="btn btn-warning flex-grow-1" onClick={searchPrice}>
                  Search
                </button>
                <button className="btn btn-secondary" onClick={() => { loadFlights(); setSearchType("all"); }}>
                  Reset
                </button>
              </div>
            </div>
          </div>
        )}
      </div>

      <div className="row">
        <div className="col-md-12">
          <div className="card">
            <div className="card-header bg-light">
              <h5 className="mb-0">Flights List ({flights.length})</h5>
            </div>
            <div className="card-body p-0">
              {flights.length === 0 ? (
                <div className="p-4 text-center text-muted">
                  No flights found
                </div>
              ) : (
                <table className="table table-hover mb-0">
                  <thead className="table-light">
                    <tr>
                      <th>Code</th>
                      <th>Carrier</th>
                      <th>Source</th>
                      <th>Destination</th>
                      <th>Cost</th>
                      <th>Action</th>
                    </tr>
                  </thead>
                  <tbody>
                    {flights.map((flight) => (
                      <tr key={flight.code}>
                        <td>
                          <strong>{flight.code}</strong>
                        </td>
                        <td>{flight.carrier}</td>
                        <td>{flight.source}</td>
                        <td>{flight.destination}</td>
                        <td>₹{flight.cost}</td>
                        <td>
                          <button
                            className="btn btn-sm btn-danger"
                            onClick={() => deleteFlight(flight.code)}
                          >
                            Delete
                          </button>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              )}
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default FlightList;