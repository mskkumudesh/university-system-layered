package lk.ijse.education.dao.custom.impl;

import lk.ijse.education.dao.SQLUtil;
import lk.ijse.education.dao.custom.PaymentDAO;
import lk.ijse.education.entity.Payment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PaymentDAOImpl implements PaymentDAO {
    @Override
    public List<Payment> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from Payment");
        List<Payment> payments = new ArrayList<>();
        while (resultSet.next()) {
            payments.add(new Payment(
               resultSet.getString(1),
               resultSet.getString(2),
               resultSet.getString(3),
               resultSet.getString(4),
               resultSet.getDate(5),
               resultSet.getDouble(6)
            ));
        }
        return payments;
    }

    @Override
    public String getLastId() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select paymentID from Payment order by paymentID desc limit 1");
        if (resultSet.next()) {
            return resultSet.getString(1);
        }
        return null;
    }

    @Override
    public boolean save(Payment payment) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("insert into payment(paymentID,studID,courseID,semesterNo,date,amount) values(?,?,?,?,?,?)",
                payment.getPaymentID(),
                payment.getStudID(),
                payment.getCourseID(),
                payment.getSemesterNo(),
                payment.getDate(),
                payment.getAmount()
        );
    }

    @Override
    public boolean update(Payment payment) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("update payment set studID = ? , courseID = ? , semesterNo = ? , date = ? , amount = ? where paymentID",
                payment.getStudID(),
                payment.getCourseID(),
                payment.getSemesterNo(),
                payment.getDate(),
                payment.getAmount(),
                payment.getPaymentID()
                );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.execute("delete from payment where paymentID = ?",id);
    }

    @Override
    public List<String> getAllIds() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select paymentID from Payment");
        List<String> ids = new ArrayList<>();
        while (resultSet.next()) {
            ids.add(resultSet.getString(1));
        }
        return ids;
    }

    @Override
    public Optional<Payment> findById(String id) throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.execute("select * from payment where paymentID = ?",id);
        if (resultSet.next()) {
            return Optional.of(new Payment(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getDate(5),
                    resultSet.getDouble(6)
            ));
        }
        return Optional.empty();
    }
}
