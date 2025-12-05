
DROP Table IF EXISTS dbo.account_tl

DROP SEQUENCE IF EXISTS account_no_Seq;

CREATE SEQUENCE dbo.account_no_seq
    AS BIGINT
    START WITH 1000000001   -- starting account number
    INCREMENT BY 1
    NO CACHE; 