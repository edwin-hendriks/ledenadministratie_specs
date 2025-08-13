-- TEST USERS AND ROLES
INSERT INTO SYS_USER
(id_                       ,username_                 ,given_name_  ,family_name_ ,email_                             ,password_) VALUES
('test_any_user'           ,'test_any_user'           ,'Any'        ,'User'       ,'any_user@xlrit.local'             ,'{noop}test_any_user')           ,
('test_user_admin'         ,'test_user_admin'         ,'User'       ,'Admin'      ,'user_admin@xlrit.local'           ,'{noop}test_user_admin')         ,
('test_mail_admin'         ,'test_mail_admin'         ,'User'       ,'Admin'      ,'mail_admin@xlrit.local'           ,'{noop}test_mail_admin')         ,
('test_application_manager','test_application_manager','Application','Manager'    ,'application_manager@xlrit.local'  ,'{noop}test_application_manager'),
('test_beheerder'          ,'test_beheerder'          ,'Be'         ,'Heerder'    ,'beheerder@xlrit.local'            ,'{noop}test_beheerder')          ,
('test_secretaris'         ,'test_secretaris'         ,'Secret'     ,'Aris'       ,'secretaris@xlrit.local'           ,'{noop}test_secretaris')         ,
('test_evenement_coord'    ,'test_evenement_coord'    ,'Compy'      ,'Coordinator','evenement_coordinator@xlrit.local','{noop}test_evenement_coord')    ,
('test_penningmeester'     ,'test_penningmeester'     ,'Penny'      ,'Meester'    ,'penningmeester@xlrit.local'       ,'{noop}test_penningmeester')     ,
('test_leden_beheerder'    ,'test_leden_beheerder'    ,'Levy'       ,'Beheerder'  ,'leden_beheerder@xlrit.local'      ,'{noop}test_leden_beheerder')    ,
('luka'                    ,'luka@xlrit.local'        ,'Luka'       ,'Hendriks'   ,'luka@xlrit.local'                 ,'{noop}luka')
;

INSERT INTO SYS_ASSIGNMENT
(user_id_                  ,role_id_) VALUES
('test_any_user'           ,'any_user')             ,
('test_user_admin'         ,'user_admin')           ,
('test_mail_admin'         ,'mail_admin')           ,
('test_application_manager','application_manager')  ,
('test_beheerder'          ,'beheerder')            ,
('test_secretaris'         ,'secretaris')           ,
('test_evenement_coord'    ,'evenement_coordinator'),
('test_penningmeester'     ,'penningmeester')       ,
('test_leden_beheerder'    ,'leden_beheerder')      ,
('luka'                    ,'any_user')             ,
('luka'                    ,'user_admin')           ,
('luka'                    ,'mail_admin')           ,
('luka'                    ,'application_manager')  ,
('luka'                    ,'beheerder')            ,
('luka'                    ,'secretaris')           ,
('luka'                    ,'evenement_coordinator'),
('luka'                    ,'penningmeester')       ,
('luka'                    ,'leden_beheerder');

update SYS_USER set active_ = true
;

-- OVERIGE TEST DATA
INSERT INTO LA_LID
(ID_    ,NUMMER_,VOORNAAM_     ,TUSSENVOEGSEL_,ACHTERNAAM_                        ,STRAAT_        ,HUISNUMMER_,POSTCODE_,PLAATS_,TELEFOON_1_  ,GEBOORTEDATUM_,IBAN_                 ,TE_NAME_VAN_IBAN_                       ,AKKOORD_,START_LIDMAATSCHAP_,EINDE_LIDMAATSCHAP_,BETALINGSPERIODE_,IS_GEPAUZEERD_,INSCHRIJVING_GEFACTUREERD_,AFWIJKENDE_CONTRIBUTIE_,BEHEERDER_ID_) VALUES
('lid01','1'    ,'Luka'        ,null          ,'TestJuniorVolleMaand'             ,'Steltsestraat','01'       ,'6663 BM','Lent' ,'06-66911522','2006-06-16'  ,'NL01 RABO 0764085586','L.K. TestJuniorVolleMaand'             ,true    ,'2022-06-26'       ,'2100-01-01'       ,'maand'          ,false         ,true                      ,null                   ,'luka'       )          ,
('lid02','2'    ,'Noelle'      ,null          ,'TestSeniorInschrijvenTijdensMaand','Steltsestraat','02'       ,'6663 BM','Lent' ,'06-78274517','2004-10-21'  ,'NL02 RABO 0954867290','N.K. TestSeniorInschrijvenTijdensMaand',true    ,'2023-02-19'       ,'2100-01-01'       ,'maand'          ,false         ,false                     ,null                   ,'test_beheerder'       ),
('lid03','3'    ,'Esther'      ,null          ,'TestUitschrijvenVoorMaand'        ,'Steltsestraat','03'       ,'6663 BM','Lent' ,'06-67217223','1971-10-21'  ,'NL03 RABO 0348153302','E. TestUitschrijvenVoorMaand'          ,true    ,'2016-02-19'       ,'2023-01-31'       ,'maand'          ,false         ,true                      ,null                   ,'luka'       )          ,
('lid04','4'    ,'Edwin'       ,null          ,'TestUitschrijvenTijdensMaand'     ,'Steltsestraat','04'       ,'6663 BM','Lent' ,'06-59165469','1973-07-27'  ,'NL04 RABO 0885876220','E.H.A. TestUitschrijvenTijdensMaand'   ,true    ,'2015-01-26'       ,'2023-02-25'       ,'maand'          ,false         ,true                      ,null                   ,'test_beheerder'       ),
('lid05','5'    ,'Anne'        ,'van'         ,'TestInEnUitschrijvenTijdensMaand' ,'Steltsestraat','05'       ,'6663 BM','Lent' ,'06-42902630','2004-10-21'  ,'NL05 RABO 0224042760','A. TestInEnUitschrijvenTijdensMaand'   ,true    ,'2023-02-19'       ,'2023-02-24'       ,'maand'          ,false         ,false                     ,null                   ,'luka'       )          ,
('lid06','6'    ,'Ben'         ,null          ,'TestInEnUitschrijvenNaMaand'      ,'Steltsestraat','06'       ,'6663 BM','Lent' ,'06-18795058','2004-10-21'  ,'NL06 RABO 0157635233','B. TestInEnUitschrijvenNaMaand'        ,true    ,'2023-03-01'       ,'2100-01-01'       ,'maand'          ,false         ,true                      ,null                   ,'test_beheerder')       ,
('lid07','7'    ,'Paul'        ,'van der'     ,'TestGepauzeerd'                   ,'Steltsestraat','07'       ,'6663 BM','Lent' ,'06-83727709','1980-11-17'  ,'NL07 RABO 0593916363','P. TestGepauzeerd'                     ,true    ,'2000-01-01'       ,'2100-01-01'       ,'maand'          ,true          ,true                      ,null                   ,'test_beheerder')       ,
('lid11','11'   ,'Christof'    ,'van der'     ,'TestJuniorVolJaar'                ,'Steltsestraat','11'       ,'6663 BM','Lent' ,'06-37048560','2006-06-16'  ,'NL08 RABO 0853270802','C. TestJuniorVolJaar'                  ,true    ,'2021-06-26'       ,'2100-01-01'       ,'jaar'           ,false         ,true                      ,null                   ,'test_beheerder'       ),
('lid12','12'   ,'Daan'        ,null          ,'TestInschrijvenTijdensJaar'       ,'Steltsestraat','12'       ,'6663 BM','Lent' ,'06-95460923','2004-10-21'  ,'NL09 RABO 0671840427','D. TestInschrijvenTijdensJaar'         ,true    ,'2023-01-19'       ,'2100-01-01'       ,'jaar'           ,false         ,true                      ,null                   ,'luka'       )          ,
('lid13','13'   ,'Edward'      ,'van de'      ,'TestInEnUitschrijvenVoorJaar'     ,'Steltsestraat','13'       ,'6663 BM','Lent' ,'06-89030584','1971-10-21'  ,'NL10 RABO 0691256952','E. TestInEnUitschrijvenVoorJaar'       ,true    ,'2016-02-19'       ,'2022-12-31'       ,'jaar'           ,false         ,true                      ,null                   ,'luka'       )          ,
('lid14','14'   ,'Ferdinant'   ,null          ,'TestUitschrijvenTijdensJaar'      ,'Steltsestraat','14'       ,'6663 BM','Lent' ,'06-32748741','1973-07-27'  ,'NL11 RABO 0335036036','F. TestUitschrijvenTijdensJaar'        ,true    ,'2015-01-26'       ,'2023-03-25'       ,'jaar'           ,false         ,true                      ,null                   ,'test_beheerder'       ),
('lid15','15'   ,'Geert-Willem','ter'         ,'TestInEnUitschrijvenTijdensJaar'  ,'Steltsestraat','15'       ,'6663 BM','Lent' ,'06-93209196','2004-10-21'  ,'NL12 RABO 0127270499','G. TestInEnUitschrijvenTijdensJaar'    ,true    ,'2023-01-19'       ,'2023-03-24'       ,'jaar'           ,false         ,true                      ,null                   ,'luka'       )          ,
('lid16','16'   ,'Herman'      ,null          ,'TestInEnUitschrijvenNaJaar'       ,'Steltsestraat','16'       ,'6663 BM','Lent' ,'06-27677266','2004-10-21'  ,'NL13 RABO 0911053581','H. TestInEnUitschrijvenNaJaar'         ,true    ,'2024-01-01'       ,'2100-01-01'       ,'jaar'           ,false         ,true                      ,null                   ,'luka'       )          ,
('lid17','17'   ,'Isa'         ,'den'         ,'EreLidMet12EuroContributie'       ,'Steltsestraat','17'       ,'6663 BM','Lent' ,'06-25397510','2004-10-21'  ,'NL13 RABO 0101010101','I. EreLidMet12EuroContribute'          ,true    ,'1980-01-01'       ,'2100-01-01'       ,'maand'          ,false         ,true                      ,12.0                   ,'luka'       )
;

INSERT INTO LA_EVENEMENT 
(ID_           ,EINDE_      ,START_      ,TITEL_                            ,BEDRAG_,PER_                        ,KAN_GEFACTUREERD_WORDEN_) VALUES
('competitie01','2023-10-21','2023-03-12','NJC Competitie TC 1.2'           ,50.00  ,'bedrag per evenement'      ,true                    )  ,
('competitie02','2023-10-21','2023-03-12','mag nog niet gefactureerd worden',50.00  ,'bedrag per evenement'      ,false                   )  ,
('competitie03','2023-10-21','2023-03-12','TC bedrag per vaste deelnemer'   ,50.00  ,'bedrag per vaste deelnemer',true                    )
;

INSERT INTO LA_AANMELDING 
(ID_           ,GEFACTUREERD_,EVENEMENT_ID_,LID_ID_,TYPE_) VALUES
('aanmelding01',false        ,'competitie01','lid01','vaste deelnemer'  ), -- levert factuur op bedrag gedeeld door het aantal vaste deelnemers. 25 euro
('aanmelding02',false        ,'competitie01','lid02','vaste deelnemer'  ), -- dezelfde factuur voor de 2de vaste deelnemer.
('aanmelding03',false        ,'competitie01','lid11','reserve deelnemer'), -- geen factuur omdat deze reserve is
('aanmelding04',false        ,'competitie02','lid11','vaste deelnemer'), -- zal niet gefactureerd mogen worden want deze competitie heeft kan_gefactureerd_worden_ op false staan.
('aanmelding05',false        ,'competitie03','lid01','vaste deelnemer'), -- levert factuur op van het opgegeven bedrag per deelnemer dus 50 euro. 
('aanmelding06',false        ,'competitie03','lid02','vaste deelnemer')  -- dito factuur. 
;

INSERT INTO LA_FACTUUR 
(ID_       ,NUMMER_  ,LID_ID_,BEDRAG_,BETAALD_,DATUM_      ,EIND_FACTUUR_PERIODE_,START_FACTUUR_PERIODE_,VERVAL_DATUM_,INTERNE_OPMERKING_,OMSCHRIJVING_                                             ) VALUES
('factuur1','2022.1' ,'lid01',15.00  ,false   ,'2022-12-02','2022-12-31'         ,'2022-12-01'          ,'2023-01-31' ,'opm.1'           ,'junior maandcontributie van 2023-02-01 tot en 2023-02-28')       ,
('factuur2','2022.2' ,'lid02',17.00  ,true    ,'2022-12-02','2022-12-31'         ,'2022-12-01'          ,'2023-01-31' ,'opm.2'           ,'senior maandcontributie van 2023-02-01 tot en 2023-02-28')       ,
('factuur3','2022.6' ,'lid12',187.00 ,true    ,'2022-12-02','2022-12-31'         ,'2022-12-01'          ,'2023-01-31' ,'opm.3'           ,'senior jaarcontributie van 2023-02-01 tot en 2023-12-31' )       ,
('factuur4','2022.10','lid02',25.00  ,false   ,'2022-12-02',NULL                 ,NULL                  ,'2023-01-31' ,'opm.4'           ,'bijdrage van de competitie NJC test case 1.2'            );

-- ALLE LEDEN KRIJGEN HET ENIGE ABONNEMENT
INSERT INTO public.la_lid_abonnementen ( abonnementen_id_, leden_id_ )
SELECT 'abonnement1' AS abonnementen_id_,
       l.id_ AS leden_id_
FROM public.la_lid l
;
