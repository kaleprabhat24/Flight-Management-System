import { useState } from "react";
import FlightService from "../services/FlightService";

function SearchFlight() {
  const [searchType, setSearchType] = useState("carrier");
  const [searchResults, setSearchResults] = useState([]);
  const [loading, setLoading] = useState(false);
  const [searchParams, setSearchParams] = useState({
    carrier: "",
    source: "",
    destination: "",
    minPrice: "",
    maxPrice: "",
  });

  const handleSearch = async () => {
    setLoading(true);
    try {
      let response;
      if (searchType === "carrier") {
        response = await FlightService.getFlightByCarrier(searchParams.carrier);
      } else if (searchType === "route") {
        response = await FlightService.getFlightByRoute(
          searchParams.source,
          searchParams.destination
        );
      } else if (searchType === "price") {
        response = await FlightService.getFlightByPriceRange(
          searchParams.minPrice,
          searchParams.maxPrice
        );
      }
      setSearchResults(response.data);
    } catch (error) {
      alert(error.response?.data || "Error performing search");
      setSearchResults([]);
    } finally {
      setLoading(false);
    }
  };

  const handleParamChange = (e) => {
    setSearchParams({
      ...searchParams,
      [e.target.name]: e.target.value,
    });
  };

  return (
    <div className="container mt-4">
      <div className="card">
        <div className="card-header bg-light">
          <h4 className="mb-0">Advanced Flight Search</h4>
        </div>
        <div className="card-body">
          <div className="row mb-4">
            <div className="col-md-12">
              <label className="form-label">Search Type:</label>
              <select
                className="form-select"
                value={searchType}
                onChange={(e) => setSearchType(e.target.value)}
              >
                <option value="carrier">By Carrier</option>
                <option value="route">By Route</option>
                <option value="price">By Price Range</option>
              </select>
            </div>
          </div>

          <div className="row mb-4">
            {searchType === "carrier" && (
              <div className="col-md-12">
                <input
                  className="form-control"
                  type="text"
                  name="carrier"
                  placeholder="Enter carrier name"
                  value={searchParams.carrier}
                  onChange={handleParamChange}
                />
              </div>
            )}

            {searchType === "route" && (
              <>
                <div className="col-md-6">
                  <input
                    className="form-control"
                    type="text"
                    name="source"
                    placeholder="Source city"
                    value={searchParams.source}
                    onChange={handleParamChange}
                  />
                </div>
                <div className="col-md-6">
                  <input
                    className="form-control"
                    type="text"
                    name="destination"
                    placeholder="Destination city"
                    value={searchParams.destination}
                    onChange={handleParamChange}
                  />
                </div>
              </>
            )}

            {searchType === "price" && (
              <>
                <div className="col-md-6">
                  <input
                    className="form-control"
                    type="number"
                    name="minPrice"
                    placeholder="Minimum price"
                    value={searchParams.minPrice}
                    onChange={handleParamChange}
                  />
                </div>
                <div className="col-md-6">
                  <input
                    className="form-control"
                    type="number"
                    name="maxPrice"
                    placeholder="Maximum price"
                    value={searchParams.maxPrice}
                    onChange={handleParamChange}
                  />
                </div>
              </>
            )}
          </div>

          <button
            className="btn btn-primary"
            onClick={handleSearch}
            disabled={loading}
          >
            {loading ? "Searching..." : "Search"}
          </button>
        </div>
      </div>

      {searchResults.length > 0 && (
        <div className="card mt-4">
          <div className="card-header bg-light">
            <h5 className="mb-0">Search Results ({searchResults.length})</h5>
          </div>
          <div className="card-body p-0">
            <table className="table table-hover mb-0">
              <thead className="table-light">
                <tr>
                  <th>Code</th>
                  <th>Carrier</th>
                  <th>Source</th>
                  <th>Destination</th>
                  <th>Cost</th>
                </tr>
              </thead>
              <tbody>
                {searchResults.map((flight) => (
                  <tr key={flight.code}>
                    <td>{flight.code}</td>
                    <td>{flight.carrier}</td>
                    <td>{flight.source}</td>
                    <td>{flight.destination}</td>
                    <td>₹{flight.cost}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}
    </div>
  );
}

export default SearchFlight;
