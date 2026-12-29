package com.dukaansaathi.controller;
import java.util.HashMap; import java.util.List; import java.util.Map;
import org.springframework.web.bind.annotation.*;
import com.dukaansaathi.model.Bill; import com.dukaansaathi.repository.BillRepository; import com.dukaansaathi.repository.ProductRepository; import com.dukaansaathi.service.CurrentUserService;
@RestController @RequestMapping("/api/dashboard")
public class DashboardController {
 private final ProductRepository products; private final BillRepository bills; private final CurrentUserService currentUserService;
 public DashboardController(ProductRepository p,BillRepository b,CurrentUserService c){products=p;bills=b;currentUserService=c;}
 @GetMapping public Map<String,Object> summary(){String owner=currentUserService.getCurrentUserId();List<Bill> all=bills.findByOwnerId(owner);int productCount=products.findByOwnerId(owner).size();double paid=all.stream().filter(b->"PAID".equalsIgnoreCase(b.getPaymentStatus())).mapToDouble(Bill::getTotal).sum();double pending=all.stream().filter(b->"UNPAID".equalsIgnoreCase(b.getPaymentStatus())||"PARTIALLY_PAID".equalsIgnoreCase(b.getPaymentStatus())).mapToDouble(Bill::getCreditAmount).sum();Map<String,Object> out=new HashMap<>();out.put("productCount",productCount);out.put("billCount",all.size());out.put("paidSales",paid);out.put("pendingAmount",pending);return out;}
}
