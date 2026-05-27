import axios from "axios";

const BASE_URL = "http://localhost:8080/flight";

class FlightService {
  getAllFlights() {
    return axios.get(BASE_URL);
  }

  addFlight(flight) {
    return axios.post(BASE_URL, flight);
  }

  deleteFlight(code) {
    return axios.delete(`${BASE_URL}/${code}`);
  }

  getFlightByCarrier(carrier) {
    return axios.get(`${BASE_URL}/carrier/${carrier}`);
  }

  getFlightByRoute(source, destination) {
    return axios.get(
      `${BASE_URL}/route`,

      {
        params: {
          source,

          destination,
        },
      },
    );
  }

  getFlightByPriceRange(minPrice, maxPrice) {
    return axios.get(
      `${BASE_URL}/price`,

      {
        params: {
          minPrice,

          maxPrice,
        },
      },
    );
  }
}

export default new FlightService();
