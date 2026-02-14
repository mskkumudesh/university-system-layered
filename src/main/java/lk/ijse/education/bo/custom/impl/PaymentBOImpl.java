package lk.ijse.education.bo.custom.impl;

import lk.ijse.education.bo.BOFactory;
import lk.ijse.education.bo.BOTypes;
import lk.ijse.education.bo.custom.PaymentBO;
import lk.ijse.education.bo.exception.NotFoundException;
import lk.ijse.education.bo.util.EntityDTOConverter;
import lk.ijse.education.dao.custom.PaymentDAO;
import lk.ijse.education.dto.PaymentDTO;
import lk.ijse.education.entity.Payment;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PaymentBOImpl implements PaymentBO {
    private final PaymentDAO paymentDAO = BOFactory.getInstance().getBO(BOTypes.PAYMENT);
    private final EntityDTOConverter converter = new EntityDTOConverter();
    @Override
    public List<PaymentDTO> getAllPayments() throws SQLException, ClassNotFoundException {
        List<Payment> payments = paymentDAO.getAll();
        List<PaymentDTO> paymentDTOs = new ArrayList<>();
        for (Payment payment : payments) {
            paymentDTOs.add(converter.getPaymentDTO(payment));
        }
        return paymentDTOs;
    }

    @Override
    public void savePayment(PaymentDTO paymentdto) throws SQLException, ClassNotFoundException {
        Payment payment = converter.getPayment(paymentdto);
        paymentDAO.save(payment);
    }

    @Override
    public void updatePayment(PaymentDTO paymentdto) throws SQLException, ClassNotFoundException {
        Payment payment = converter.getPayment(paymentdto);
        paymentDAO.update(payment);

    }

    @Override
    public void deletePayment(String id) throws SQLException, ClassNotFoundException {
        paymentDAO.delete(id);

    }

    @Override
    public String loadNextID() throws SQLException, ClassNotFoundException {
        String lastID = paymentDAO.getLastId();
        char tableChar = 'P';
        if (lastID != null) {
            String lastNumberingString = lastID.substring(1) ;
            int lastIDNumber = Integer.parseInt(lastNumberingString);
            int nextIdNumber = lastIDNumber + 1;
            return String.format(tableChar + "%03d", nextIdNumber);
        }
        return tableChar + "001";
        }

    @Override
    public PaymentDTO searchPayment(String paymentID) throws SQLException, ClassNotFoundException {
        Optional<Payment> p1 = paymentDAO.findById(paymentID);
        if (p1.isEmpty()) {
            throw new NotFoundException("payment not found");
        }
        return converter.getPaymentDTO(p1.get());
    }
}
