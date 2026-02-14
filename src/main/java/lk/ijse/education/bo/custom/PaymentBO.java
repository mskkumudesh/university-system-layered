package lk.ijse.education.bo.custom;

import lk.ijse.education.bo.SuperBO;
import lk.ijse.education.dto.PaymentDTO;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface PaymentBO extends SuperBO {
    List<PaymentDTO> getAllPayments() throws SQLException, ClassNotFoundException;
    void savePayment(PaymentDTO payment) throws SQLException, ClassNotFoundException;
    void updatePayment(PaymentDTO payment) throws SQLException, ClassNotFoundException;
    void deletePayment(String id) throws SQLException, ClassNotFoundException;
    String loadNextID() throws SQLException, ClassNotFoundException;
    PaymentDTO searchPayment(String paymentID) throws SQLException, ClassNotFoundException;
}
