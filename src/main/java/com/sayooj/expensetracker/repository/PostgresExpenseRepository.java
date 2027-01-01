package com.sayooj.expensetracker.repository;

import com.sayooj.expensetracker.model.Category;
import com.sayooj.expensetracker.model.Expense;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Repository
public class PostgresExpenseRepository implements ExpenseRepository{
    private final String url;
    private final String user;
    private final String password;

    public PostgresExpenseRepository(@Value("${db.url}") String url, @Value("${db.user}") String user, @Value("${db.password}") String password){
        this.url=url;
        this.user=user;
        this.password=password;
    }

    private Expense mapRow(ResultSet rs) throws SQLException {
        return new Expense(
          rs.getLong("id"),
          rs.getBigDecimal("amount"), Category.valueOf(rs.getString("category")),
          rs.getString("description"),rs.getDate("expense_date").toLocalDate()
        );
    }


    @Override
    public Expense save(Expense expense) {
        String sql="INSERT INTO expenses(description,amount,category,expense_date) VALUES(?,?,?,?) RETURNING *";
        try(Connection conn=DriverManager.getConnection(url,user,password);
        PreparedStatement smnt= conn.prepareStatement(sql);
        ) {
            smnt.setString(1,expense.getDescription());
            smnt.setBigDecimal(2,expense.getAmount());
            smnt.setString(3,expense.getCategory().name());
            smnt.setDate(4, Date.valueOf(expense.getDate()));
            ResultSet rs= smnt.executeQuery();
            if(rs.next()){
                return mapRow(rs);
            }else{
                throw new SQLException("Inserting expense failed, no row returned.");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Expense> findAll() {
        String sql = "SELECT * FROM expenses ORDER BY id";
        List<Expense> expenses = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement smnt = conn.prepareStatement(sql);
             ResultSet rs = smnt.executeQuery();) {

            while (rs.next()) {
                expenses.add(mapRow(rs));
            }
            return expenses;
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }

    @Override
    public Optional<Expense> findById(Long id) {

        String sql="SELECT * FROM expenses WHERE id=?";
        try(Connection conn=DriverManager.getConnection(url,user,password);
        PreparedStatement smnt= conn.prepareStatement(sql);
        ) {
            smnt.setLong(1,id);
            ResultSet rs= smnt.executeQuery();
            if(rs.next()){
                return Optional.of(mapRow(rs));
            }else {
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean deleteById(Long id) {
        String sql="DELETE FROM expenses WHERE id=?";
        try(Connection conn=DriverManager.getConnection(url,user,password);
            PreparedStatement smnt= conn.prepareStatement(sql);){

            smnt.setLong(1,id);
            int rowsAffected= smnt.executeUpdate();
            return rowsAffected>0;
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean updateById(Long id,Expense expense) {
        String sql="UPDATE expenses SET description=?,amount=?,category=?,expense_date=? WHERE id=?";
        try(Connection conn=DriverManager.getConnection(url,user,password);
            PreparedStatement smnt=conn.prepareStatement(sql);
        ) {
            smnt.setString(1,expense.getDescription());
            smnt.setBigDecimal(2,expense.getAmount());
            smnt.setString(3,expense.getCategory().name());
            smnt.setDate(4, Date.valueOf(expense.getDate()));

            smnt.setLong(5,id);
            int rowsAffected=smnt.executeUpdate();
            return rowsAffected>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
