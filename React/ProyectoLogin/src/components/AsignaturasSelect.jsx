function AsignaturasSelect({ asignatura, setAsignatura }) {
  return (
    <select
      className="asignaturas-select"
      value={asignatura}
      onChange={(e) => setAsignatura(e.target.value)}
    >
      <option value="">Selecciona una asignatura</option>
      <option>Matemáticas</option>
      <option>Lengua</option>
      <option>Historia</option>
      <option>Física</option>
    </select>
  )
}

export default AsignaturasSelect