import { useEffect, useState } from "react";
import { getPersons, setApiUrl } from "./api";
import PersonForm from "./components/PersonForm";
import PersonList from "./components/PersonList";
import "bootstrap/dist/css/bootstrap.min.css";

// TU COMPAÑERO TE PASARÁ LA URL
// Ejemplo: setApiUrl("http://localhost:8080/demoJPA");
setApiUrl(""); 

export default function App() {

    const [persons, setPersons] = useState([]);
    const [selectedId, setSelectedId] = useState(null);

    function loadData() {
        getPersons().then(data => setPersons(data));
    }

    useEffect(() => {
        loadData();
    }, []);

    return (
        <div className="container mt-4">
            <div className="row">

                <div className="col-md-4">
                    <PersonForm
                        selectedId={selectedId}
                        reload={loadData}
                        cancelEdit={() => setSelectedId(null)}
                    />
                </div>

                <div className="col-md-8">
                    <PersonList
                        persons={persons}
                        reload={loadData}
                        selectEdit={id => setSelectedId(id)}
                    />
                </div>

            </div>
        </div>
    );
}
