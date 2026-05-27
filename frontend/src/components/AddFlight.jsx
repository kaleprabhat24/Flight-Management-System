import { useState } from "react";
import FlightService from "../services/FlightService";

function AddFlight({ refresh }) {

    const [flight,setFlight]=useState({

        code:"",
        carrier:"",
        source:"",
        destination:"",
        cost:""

    });

    const handleChange = (e) => {
        setFlight({
            ...flight,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            await FlightService.addFlight(flight);
            alert("Flight Added");
            setFlight({
                code: "",
                carrier: "",
                source: "",
                destination: "",
                cost: ""
            });
            refresh();
        } catch (error) {
            alert(error.response.data);
        }
    };

    return (
        <div className="card p-4 mb-4">
            <h3 className="mb-3">Add New Flight</h3>
            <form onSubmit={handleSubmit}>
                <div className="mb-3">
                    <input
                        className="form-control"
                        type="text"
                        name="code"
                        placeholder="Flight Code"
                        value={flight.code}
                        onChange={handleChange}
                        required
                    />
                </div>
                <div className="mb-3">
                    <input
                        className="form-control"
                        type="text"
                        name="carrier"
                        placeholder="Carrier"
                        value={flight.carrier}
                        onChange={handleChange}
                        required
                    />
                </div>
                <div className="mb-3">
                    <input
                        className="form-control"
                        type="text"
                        name="source"
                        placeholder="Source"
                        value={flight.source}
                        onChange={handleChange}
                        required
                    />
                </div>
                <div className="mb-3">
                    <input
                        className="form-control"
                        type="text"
                        name="destination"
                        placeholder="Destination"
                        value={flight.destination}
                        onChange={handleChange}
                        required
                    />
                </div>
                <div className="mb-3">
                    <input
                        className="form-control"
                        type="number"
                        name="cost"
                        placeholder="Cost"
                        value={flight.cost}
                        onChange={handleChange}
                        required
                    />
                </div>
                <button type="submit" className="btn btn-success">
                    Save Flight
                </button>
            </form>
        </div>
    );

}

export default AddFlight;