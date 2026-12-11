package com.salesanalyticsplatform.cliente;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByEmail(String email);

    boolean existsByCpfCnpj(String cpfCnpj);

    boolean existsByEmailAndIdNot(String email, Long id);

    boolean existsByCpfCnpjAndIdNot(String cpfCnpj, Long id);

}