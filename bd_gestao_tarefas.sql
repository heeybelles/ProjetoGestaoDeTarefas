--
-- PostgreSQL database dump
--

\restrict CgWp8F5WlTIaoaHG8aUhPZkalTET917pK556JVJFwKph3aOQE7KxLAss4hyPof1

-- Dumped from database version 18.3
-- Dumped by pg_dump version 18.3

-- Started on 2026-03-01 17:57:44

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 219 (class 1259 OID 16387)
-- Name: tb_tarefas; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.tb_tarefas (
    id bigint NOT NULL,
    nm_tarefa character varying,
    ds_tarefa character varying,
    status_tarefa character varying,
    categoria_tarefa character varying
);


ALTER TABLE public.tb_tarefas OWNER TO postgres;

--
-- TOC entry 220 (class 1259 OID 16390)
-- Name: tb_tarefas_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.tb_tarefas ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.tb_tarefas_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 5003 (class 0 OID 16387)
-- Dependencies: 219
-- Data for Name: tb_tarefas; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.tb_tarefas (id, nm_tarefa, ds_tarefa, status_tarefa, categoria_tarefa) FROM stdin;
2	Atividade de Web III	Números primos com python	FINALIZADO	Programação Web
1	Atividade de Java II	vai dar certo	FINALIZADO	Atividade
\.


--
-- TOC entry 5010 (class 0 OID 0)
-- Dependencies: 220
-- Name: tb_tarefas_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.tb_tarefas_id_seq', 4, true);


-- Completed on 2026-03-01 17:57:44

--
-- PostgreSQL database dump complete
--

\unrestrict CgWp8F5WlTIaoaHG8aUhPZkalTET917pK556JVJFwKph3aOQE7KxLAss4hyPof1

