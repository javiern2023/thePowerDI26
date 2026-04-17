function Login({ usuario, contrasena, rol, setUsuario, setContrasena, setRol, handleLogin, mensaje }) {
  const isDisabled = usuario === "" || contrasena === "" || rol === "Selecciona una opción";

  return (
    <div className="login-container">
      {/* Logo en la esquina superior derecha */}
        <img src="logo.png" alt="Logo" className="logo" />
      
      <h1>Login</h1>

      <input
        type="text"
        placeholder="Usuario"
        value={usuario}
        onChange={e => setUsuario(e.target.value)}
      />

      <input
        type="password"
        placeholder="Contraseña"
        value={contrasena}
        onChange={e => setContrasena(e.target.value)}
      />

      <select value={rol} onChange={e => setRol(e.target.value)}>
        <option>Selecciona una opción</option>
        <option>Profesor</option>
        <option>Alumno</option>
      </select>

      <button onClick={handleLogin} disabled={isDisabled}>
        Acceder
      </button>

      {mensaje && <p style={{ color: "red" }}>{mensaje}</p>}
    </div>
  );
}

function PanelInfo({ usuario, rol, handleLogout }) {
  return (
    <div className="panel-container">
      <h1>Bienvenido, {usuario}!</h1>
      <p>Rol seleccionado: {rol}</p>
      <p>Aquí puedes mostrar información importante.</p>
      <button onClick={handleLogout}>Cerrar sesión</button>
    </div>
  );
}

function App() {
  const [usuario, setUsuario] = React.useState("");
  const [contrasena, setContrasena] = React.useState("");
  const [rol, setRol] = React.useState("Selecciona una opción");
  const [logueado, setLogueado] = React.useState(false);
  const [mensaje, setMensaje] = React.useState("");

  const handleLogin = () => {
    // Validación simple: usuario admin y contraseña 1234
    if (usuario === "admin" && contrasena === "1234") {
      setLogueado(true);
      setMensaje("");
    } else {
      setMensaje("Usuario, contraseña o rol incorrecto");
    }
  };

  const handleLogout = () => {
    setLogueado(false);
    setUsuario("");
    setContrasena("");
    setRol("Selecciona una opción");
    setMensaje("");
  };

  // Limpiar mensaje al escribir o cambiar rol
  React.useEffect(() => {
    if (mensaje) setMensaje("");
  }, [usuario, contrasena, rol]);

  return (
    <div>
      {logueado ? (
        <PanelInfo usuario={usuario} rol={rol} handleLogout={handleLogout} />
      ) : (
        <Login
          usuario={usuario}
          contrasena={contrasena}
          rol={rol}
          setUsuario={setUsuario}
          setContrasena={setContrasena}
          setRol={setRol}
          handleLogin={handleLogin}
          mensaje={mensaje}
        />
      )}
    </div>
  );
}