import logo from "../assets/logo.png"

function Login({
  usuario,
  contrasena,
  rol,
  setUsuario,
  setContrasena,
  setRol,
  handleLogin,
  mensaje,
}) {
  const botonActivo = usuario && contrasena && rol && rol !== "Selecciona una opción"

  return (
    <div className="login-page">
      <div className="login-card">
        <img src={logo} className="logo-login" alt="Logo" />
        <h2>Iniciar sesión</h2>

        <input
          type="text"
          placeholder="Usuario"
          value={usuario}
          onChange={(e) => setUsuario(e.target.value)}
        />
        <input
          type="password"
          placeholder="Contraseña"
          value={contrasena}
          onChange={(e) => setContrasena(e.target.value)}
        />
        <select value={rol} onChange={(e) => setRol(e.target.value)}>
          <option>Selecciona una opción</option>
          <option>Profesor</option>
          <option>Alumno</option>
        </select>

        <button onClick={handleLogin} disabled={!botonActivo}>
          Entrar
        </button>

        {mensaje && <div className="error">{mensaje}</div>}
      </div>
    </div>
  )
}

export default Login