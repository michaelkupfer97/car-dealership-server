package dealership.repository;

import dealership.domain.Deal;
import dealership.exceptions.DealNotFoundException;
import dealership.exceptions.DuplicateDealException;

import java.util.List;

public class DealRepository {
    private final InMemoryRepository<Deal, String> repo =
            new InMemoryRepository<>(Deal::getDealId, DealNotFoundException::new, DuplicateDealException::new);

    public void add(Deal deal) {
        repo.add(deal);
    }

    public Deal findDealById(String dealId) {
        if (dealId == null || dealId.isBlank()) throw new IllegalArgumentException("dealId must not be blank");
        return repo.findById(dealId);
    }

    public List<Deal> findAllDeals() {
        return repo.findAll();
    }

    public void removeDealById(String dealId) {
        if (dealId == null || dealId.isBlank()) throw new IllegalArgumentException("dealId must not be blank");
        repo.removeById(dealId);
    }
}

