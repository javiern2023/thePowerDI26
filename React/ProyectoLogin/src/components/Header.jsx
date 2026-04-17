import logo from "../assets/logo.png"

function Header({ usuario, rol, onLogout }) {
  return (
    <header className="header">
      <div className="header-left">
        <img src={logo} className="header-logo" alt="Logo" />
        <div>
          <h3>Bienvenido {usuario}</h3>
          <span>{rol}</span>
        </div>
      </div>

      <button className="logout-btn" onClick={onLogout}>
        Cerrar sesión
      </button>
    </header>
  )
}

export default Header