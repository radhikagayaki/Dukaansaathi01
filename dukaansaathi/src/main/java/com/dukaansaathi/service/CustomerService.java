package com.dukaansaathi.service;
import java.util.List; import org.springframework.stereotype.Service; import com.dukaansaathi.model.Customer; import com.dukaansaathi.repository.CustomerRepository;
@Service public class CustomerService {
 private final CustomerRepository repo; private final CurrentUserService currentUserService;
 public CustomerService(CustomerRepository r,CurrentUserService c){repo=r;currentUserService=c;}
 public List<Customer> all(){return repo.findByOwnerId(currentUserService.getCurrentUserId());}
 public Customer getById(String id){return repo.findByIdAndOwnerId(id,currentUserService.getCurrentUserId()).orElseThrow(()->new IllegalArgumentException("Customer not found"));}
 public Customer create(Customer c){String owner=currentUserService.getCurrentUserId();validate(c);String phone=c.getPhone().trim();if(repo.existsByPhoneAndOwnerId(phone,owner))throw new IllegalArgumentException("Customer with this phone number already exists");c.setId(null);c.setName(c.getName().trim());c.setPhone(phone);c.setOwnerId(owner);return repo.save(c);}
 public Customer update(String id,Customer r){Customer c=getById(id);validate(r);String phone=r.getPhone().trim();if(!phone.equals(c.getPhone())&&repo.existsByPhoneAndOwnerId(phone,currentUserService.getCurrentUserId()))throw new IllegalArgumentException("Customer with this phone number already exists");c.setName(r.getName().trim());c.setPhone(phone);return repo.save(c);}
 public String delete(String id){repo.delete(getById(id));return "Customer deleted successfully";}
 private void validate(Customer c){if(c==null||c.getName()==null||c.getName().isBlank())throw new IllegalArgumentException("Customer name is required");if(c.getPhone()==null||!c.getPhone().trim().matches("[6-9][0-9]{9}"))throw new IllegalArgumentException("Enter a valid 10-digit mobile number");}
}
