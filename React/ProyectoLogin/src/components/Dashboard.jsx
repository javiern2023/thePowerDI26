import { useState } from "react"
import Header from "./Header.jsx"
import AsignaturasSelect from "./AsignaturasSelect.jsx"
import Buscador from "./Buscador.jsx"
import TablaAlumnos from "./TablaAlumnos.jsx"

function Dashboard({ usuario, rol, onLogout }) {
  const [asignatura, setAsignatura] = useState("")
  const [filtro, setFiltro] = useState("")

  return (
    <div className="dashboard">
      <Header usuario={usuario} rol={rol} onLogout={onLogout} />

      {rol === "Profesor" && (
        <div className="panel">
          <div className="panel-top">
            <Buscador filtro={filtro} setFiltro={setFiltro} />
            <AsignaturasSelect asignatura={asignatura} setAsignatura={setAsignatura} />
          </div>
          <TablaAlumnos asignatura={asignatura} filtro={filtro} />
        </div>
      )}
    </div>
  )
}

export default Dashboard