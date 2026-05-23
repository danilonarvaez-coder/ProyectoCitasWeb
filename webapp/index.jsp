<h1>Registrar Cita</h1>
<form action="CitaServlet" method="post">
Paciente: <input type="text" name="paciente"><br>
Medico: <input type="text" name="medico"><br>
Fecha: <input type="date" name="fecha"><br>
Motivo: <input type="text" name="motivo"><br>
<button type="submit">Guardar</button>
</form>

<a href="CitaServlet?accion=listar">Ver citas</a>