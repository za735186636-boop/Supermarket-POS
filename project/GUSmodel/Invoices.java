package project.GUSmodel;

import java.util.Date;

public class Invoices {

    protected int invoiceId;
    protected Date invoicDate;
    protected Person person;

    public Invoices() {
    }

    public Invoices(int invoiceId, Date invoicDate, Person person) {
        this.invoiceId = invoiceId;
        this.invoicDate = invoicDate;
        this.person = person;
    }

    public int getInvoiceId() {
        return invoiceId;
    }

    public Date getInvoicDate() {
        return invoicDate;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Invoices{");
        sb.append("invoiceId=").append(invoiceId);
        sb.append(", invoicDate=").append(invoicDate);
        sb.append(", person=").append(person != null ? person.getName() : "NOone");
        sb.append('}');
        return sb.toString();
    }

}
