package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.Company;

public class CompanyRepository {

    private static final List<Company> companies = new ArrayList<>();

    private CompanyRepository() {
    }

    public static void addCompany(Company company) {
        if (company != null) {
            companies.add(company);
        }
    }

    public static List<Company> getAllCompanies() {
        return new ArrayList<>(companies);
    }

    public static Company getCompanyById(String id) {
        if (id == null) return null;

        for (Company company : companies) {
            if (id.equals(company.getId())) {
                return company;
            }
        }

        return null;
    }

    public static List<Company> getVerifiedCompanies() {
        List<Company> result = new ArrayList<>();

        for (Company company : companies) {
            if (company.isVerified()) {
                result.add(company);
            }
        }

        return result;
    }

    public static void removeCompany(String id) {
        if (id == null) return;

        for (int i = companies.size() - 1; i >= 0; i--) {
            if (id.equals(companies.get(i).getId())) {
                companies.remove(i);
            }
        }
    }

    public static int getCompanyCount() {
        return companies.size();
    }

    public static void clearCompanies() {
        companies.clear();
    }
}
