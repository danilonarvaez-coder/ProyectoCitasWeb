package dao;

import config.Conexion;
import modelo.Cita;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {

    public List<Cita> listar() {
        List<Cita> lista = new ArrayList<>();

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM citas");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cita c = new Cita();
                c.setId(rs.getInt("id"));
                c.setPaciente(rs.getString("paciente"));
                c.setMedico(rs.getString("medico"));
                c.setFecha(rs.getString("fecha"));
                c.setMotivo(rs.getString("motivo"));
                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void insertar(Cita c) {
        if (c.getPaciente().isEmpty()) {
            System.out.println("Paciente vacío");
            return;
        }

        String sql = "INSERT INTO citas(paciente, medico, fecha, motivo) VALUES (?,?,?,?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getPaciente());
            ps.setString(2, c.getMedico());
            ps.setString(3, c.getFecha());
            ps.setString(4, c.getMotivo());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement("DELETE FROM citas WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}