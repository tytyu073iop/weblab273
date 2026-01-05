package by.bsu.biryuk.weblab273;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import javax.security.auth.login.AccountNotFoundException;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
public class MyRestController {

    private final AccountsRepository repository;

    MyRestController(AccountsRepository repository) {
    this.repository = repository;
  }

    @GetMapping("/accounts")
    public List<Account> getAccounts() {
        return (List<Account>) repository.findAll();
    }

    @GetMapping("/accounts/{id}")
    public Account getAccount(@PathVariable int id) throws AccountNotFoundException {
        return repository.findById(id).orElseThrow(() -> new AccountNotFoundException());
    }

    @PostMapping("/accounts")
    public void addAccount(@RequestBody Account entity) {
        repository.save(entity);
    }

    @PutMapping("accounts/{id}")
    public void updateAccount(@PathVariable int id, @RequestBody Account entity) throws AccountNotFoundException {
        Account acc = repository.findById(id).orElseThrow(() -> new AccountNotFoundException());
        acc.setActive(entity.isActive());
        acc.setBalance(entity.getBalance());
        repository.save(acc);
    }
    
    @DeleteMapping("accounts/{id}")
    public void deleteAccount(@PathVariable int id) {
        repository.deleteById(id);
    }

    @PostMapping("/test")
    public void postMethodName() {
        Account acc = new Account();
        acc.setActive(true);
        acc.setBalance(1000.0);
        repository.save(acc);
    }
    
    
}
