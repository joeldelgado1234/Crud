import { useState, useEffect } from "react";
import { createPerson, updatePerson, getPerson } from "../api";

export default function PersonForm({ selectedId, reload, cancelEdit }) {

    const [form, setForm] = useState({
        name: "",
        lastName: "",
        age: ""
    });

    // Cuando seleccionas una persona para editar
    useEffect(() => {
        if (selectedId) {
            getPerson(selectedId).then(data => setForm(data));
        }
    }, [selectedId]);

    function handleChange(e) {
        setForm({ ...form, [e.target.name]: e.target.value });
    }

    async function handleSubmit(e) {
        e.preventDefault();

        if (selectedId) {
            await updatePerson(selectedId, form);
        } else {
            await createPerson(form);
        }

        setForm({ name: "", lastName: "", age: "" });
        reload();
        cancelEdit();
    }

    return (
        <div className="card p-3">
            <h4>{selectedId ? "Editar Persona" : "Nueva Persona"}</h4>

            <form onSubmit={handleSubmit}>
                <input
                    className="form-control mb-2"
                    name="name"
                    placeholder="Nombre"
                    value={form.name}
                    onChange={handleChange}
                    required
                />

                <input
                    className="form-control mb-2"
                    name="lastName"
                    placeholder="Apellido"
                    value={form.lastName}
                    onChange={handleChange}
                    required
                />

                <input
                    type="number"
                    className="form-control mb-2"
                    name="age"
                    placeholder="Edad"
                    value={form.age}
                    onChange={handleChange}
                    required
                />

                <button className="btn btn-primary w-100">
                    {selectedId ? "Actualizar" : "Crear Persona"}
                </button>

                {selectedId && (
                    <button
                        type="button"
                        className="btn btn-secondary w-100 mt-2"
                        onClick={cancelEdit}
                    >
                        Cancelar
                    </button>
                )}
            </form>
        </div>
    );
}

