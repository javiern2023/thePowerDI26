import { useState } from "react"

const datosIniciales = [
  { dni: "12345678A", nombre: "Juan", apellidos: "Pérez", nota: 7 },
  { dni: "23456789B", nombre: "Ana", apellidos: "García", nota: 9 },
  { dni: "34567890C", nombre: "Luis", apellidos: "Martín", nota: 6 },
]

function TablaAlumnos({ asignatura, filtro }) {
  const [alumnos, setAlumnos] = useState(datosIniciales)

  const handleNotaChange = (index, value) => {
    const nuevosAlumnos = [...alumnos]
    nuevosAlumnos[index].nota = value
    setAlumnos(nuevosAlumnos)
  }

  const alumnosFiltrados = alumnos.filter((a) =>
    a.dni.includes(filtro) ||
    a.nombre.toLowerCase().includes(filtro.toLowerCase()) ||
    a.apellidos.toLowerCase().includes(filtro.toLowerCase())
  )

  if (!asignatura) return <p>Selecciona una asignatura</p>

  return (
    <table className="tabla">
      <thead>
        <tr>
          <th>DNI</th>
          <th>Nombre</th>
          <th>Apellidos</th>
          <th>Nota</th>
        </tr>
      </thead>
      <tbody>
        {alumnosFiltrados.map((a, i) => (
          <tr key={i}>
            <td>{a.dni}</td>
            <td>{a.nombre}</td>
            <td>{a.apellidos}</td>
            <td>
              <input
                type="number"
                className="nota-input"
                value={a.nota}
                onChange={(e) => handleNotaChange(i, e.target.value)}
                onBlur={() => console.log(`Nota guardada: ${a.nota}`)}
              />
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  )
}

export default TablaAlumnos