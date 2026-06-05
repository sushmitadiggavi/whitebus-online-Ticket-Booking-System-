package com.s13sh.white_bus.service.implementation;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;

import com.s13sh.white_bus.dao.AgencyDao;
import com.s13sh.white_bus.dao.CustomerDao;
import com.s13sh.white_bus.dto.Customer;
import com.s13sh.white_bus.dto.TripOrder;
import com.s13sh.white_bus.helper.AES;
import com.s13sh.white_bus.helper.MailSendingHelper;
import com.s13sh.white_bus.service.CustomerService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Service
public class CustomerServiceImplementation implements CustomerService {

	@Autowired
	CustomerDao customerDao;

	@Autowired
	AgencyDao agencyDao;

	@Autowired
	MailSendingHelper mailSendingHelper;

	@Override
	public String signup(@Valid Customer customer, BindingResult result, HttpSession session) {
		if (!customer.getPassword().equals(customer.getCpassword()))
			result.rejectValue("cpassword", "error.cpassword", "* Password and Confirm Password Should be Matching");
		if (customerDao.checkEmail(customer.getEmail()) || agencyDao.checkEmail(customer.getEmail()))
			result.rejectValue("email", "error.email", "* Email Should be Unique");
		if (customerDao.checkMobile(customer.getMobile()) || agencyDao.checkMobile(customer.getMobile()))
			result.rejectValue("mobile", "error.mobile", "* Mobile Number Should be Unique");

		if (result.hasErrors())
			return "customer-signup.html";
		else {
			customerDao.deleteIfExists(customer);
			customer.setCpassword(AES.encrypt(customer.getCpassword(), "123"));
			customer.setPassword(AES.encrypt(customer.getPassword(), "123"));
			customer.setOtp(new Random().nextInt(100000, 1000000));
			System.out.println("Otp - " + customer.getOtp());
			customerDao.save(customer);
			if (mailSendingHelper.sendEmail(customer)) {
				session.setAttribute("successMessage", "Otp Sent Success");
				return "redirect:/customer/send-otp/" + customer.getId() + "";
			} else {
				session.setAttribute("failMessage", "⚠️ Email service not configured. Please proceed with this OTP: " + customer.getOtp());
				return "redirect:/customer/send-otp/" + customer.getId() + "";
			}

		}
	}

	@Override
	public String verifyOtp(int id, int otp, HttpSession session) {
		Customer customer = customerDao.findById(id);
		if (customer.getOtp() == otp) {
			customer.setStatus(true);
			customerDao.save(customer);
			session.setAttribute("customer", customer);
			session.setAttribute("successMessage", "Otp Verified Success");
			return "redirect:/";
		} else {
			session.setAttribute("failMessage", "Invalid Otp, Try Again");
			return "redirect:/customer/send-otp/" + customer.getId() + "";
		}
	}

	@Override
	public String resendOtp(int id, HttpSession session) {
		Customer customer = customerDao.findById(id);
		customer.setOtp(new Random().nextInt(100000, 1000000));
		System.out.println("Otp - " + customer.getOtp());
		customerDao.save(customer);
		if (mailSendingHelper.sendEmail(customer)) {
			session.setAttribute("successMessage", "Otp Re-Sent Success");
			return "redirect:/customer/send-otp/" + customer.getId() + "";
		} else {
			session.setAttribute("failMessage", "⚠️ Email service not configured. Please proceed with this OTP: " + customer.getOtp());
			return "redirect:/customer/send-otp/" + customer.getId() + "";
		}
	}

	@Override
	public String viewbookings(HttpSession session, ModelMap map) {
		Customer customer = (Customer) session.getAttribute("customer");
		if (customer == null) {
			session.setAttribute("failMessage", "First Login to Book");
			return "redirect:/login";
		} else {
			List<TripOrder> orders=customer.getTripOrders();
			if(orders.isEmpty()) {
				session.setAttribute("failMessage", "No Bookings Yet");
				return "redirect:/";
			}
			else {
				map.put("orders", orders);
				return "view-bookings.html";
			}
		}
	}

}
