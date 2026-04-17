import { useState } from "react"
import Login from "./components/Login.jsx"
import Dashboard from "./components/Dashboard.jsx"
import "./App.css"

function App() {
  const [usuario, setUsuario] = useState("")
  const [contrasena, setContrasena] = useState("")
  const [rol, setRol] = useState("")
  const [logueado, setLogueado] = useState(false)
  const [mensaje, setMensaje] = useState("")

  const handleLogin = () => {
    if (usuario && contrasena && rol) {
      // Aquí validación temporal
      setLogueado(true)
      setMensaje("")
    } else {
      setMensaje("Todos los campos son obligatorios")
    }
  }

  const handleLogout = () => {
    setLogueado(false)
    setUsuario("")
    setContrasena("")
    setRol("")
  }

  return (
    <div>
      {logueado ? (
        <Dashboard usuario={usuario} rol={rol} onLogout={handleLogout} />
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
  )
}

export default App