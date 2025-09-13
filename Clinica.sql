SELECT nome,
       TIMESTAMPDIFF(YEAR, data_nascimento, CURDATE()) AS idade_anos,
       TIMESTAMPDIFF(MONTH, data_nascimento, CURDATE()) % 12 AS idade_meses
FROM pets;