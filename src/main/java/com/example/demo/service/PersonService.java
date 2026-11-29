package com.example.demo.service;


import com.example.demo.model.Person;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.web.context.WebApplicationContext;



import java.util.ArrayList;
import java.util.List;

@Service
@Scope(
        value = WebApplicationContext.SCOPE_SESSION,
        proxyMode = ScopedProxyMode.TARGET_CLASS
)
public class PersonService {
    private List<Person> people;

    @PostConstruct
    public void initialize() {
        people = new ArrayList<>(List.of(
                new Person("Anna", "Kowalska"),
                new Person("Jan", "Nowak")
        ));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int id) {
        checkId(id);
        return people.get(id);
    }

    public Person addPerson(Person person) {
        people.add(person);
        return person;
    }

    public Person setPerson(int id, Person person) {
        checkId(id);
        people.set(id, person);
        return person;
    }

    public void removePerson(int id) {
        checkId(id);
        people.remove(id);
    }

    private void checkId(int id) {
        if (id < 0 || id >= people.size()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Nie znaleziono osoby o takim numerze"
            );
        }
    }
}
