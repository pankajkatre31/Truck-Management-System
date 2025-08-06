package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TruckService {

    public void addTruck(Truck truck) {
        String sql = "INSERT INTO truck (name, model, capacity, driver_name) VALUES (?, ?, ?, ?)";
        try {
            Connection connection = ConnectionDetails.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, truck.getName());
            preparedStatement.setString(2, truck.getModel());
            preparedStatement.setInt(3, truck.getCapacity());
            preparedStatement.setString(4, truck.getDriver_name());

            int update = preparedStatement.executeUpdate();
            System.out.println("Row inserted: " + update);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Truck getTruckById(int id) {
        String sql = "SELECT * FROM truck WHERE id = ?";
        Truck truck = null;
        try {
            Connection connection = ConnectionDetails.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                truck = new Truck(); // You forgot to initialize the object
                truck.setId(resultSet.getInt("id"));
                truck.setName(resultSet.getString("name"));
                truck.setModel(resultSet.getString("model"));
                truck.setCapacity(resultSet.getInt("capacity"));
                truck.setDriver_name(resultSet.getString("driver_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return truck;
    }

    public void updateTruck(Truck truck) {
        String sql = "UPDATE truck SET name = ?, model = ?, capacity = ?, driver_name = ? WHERE id = ?";
        try {
            Connection connection = ConnectionDetails.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, truck.getName());
            preparedStatement.setString(2, truck.getModel());
            preparedStatement.setInt(3, truck.getCapacity());
            preparedStatement.setString(4, truck.getDriver_name());
            preparedStatement.setInt(5, truck.getId());

            int update = preparedStatement.executeUpdate();
            System.out.println("Row updated: " + update);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Truck> getAllTrucks() {
        String sql = "SELECT * FROM truck";
        List<Truck> trucks = new ArrayList<>();
        try {
            Connection connection = ConnectionDetails.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                Truck truck = new Truck();
                truck.setId(resultSet.getInt("id"));
                truck.setName(resultSet.getString("name"));
                truck.setModel(resultSet.getString("model"));
                truck.setCapacity(resultSet.getInt("capacity"));
                truck.setDriver_name(resultSet.getString("driver_name"));
                trucks.add(truck);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return trucks;
    }

    public void deleteTruck(int id) {
        String deleteQuery = "DELETE FROM truck WHERE id = ?";
        try {
            Connection connection = ConnectionDetails.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(deleteQuery);
            preparedStatement.setInt(1, id);
            int update = preparedStatement.executeUpdate();
            System.out.println("Row deleted: " + update);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
