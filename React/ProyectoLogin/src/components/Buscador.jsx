function Buscador({ filtro, setFiltro }) {
  return (
    <input
      type="text"
      className="buscador"
      placeholder="Buscar por DNI, nombre o apellidos..."
      value={filtro}
      onChange={(e) => setFiltro(e.target.value)}
    />
  )
}

export default Buscador