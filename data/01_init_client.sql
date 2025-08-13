INSERT INTO LA_PARAMETER
(id_                      ,is_safe_to_change_,start_            ,end_              ,name_                  ,description_                                                                          ,value_                          ) VALUES
('param_organization'     ,true              ,'2000-07-01 08:15','2099-01-01 00:00','organisatie'          ,'Naam van vereniging/organisatie'                                                     ,'Badmintonvereniging ‘t Pluumke')                                         ,
('param_site'             ,true              ,'2000-07-01 08:15','2099-01-01 00:00','site'                 ,'URL van de site'                                                                     ,'https://la.pluumke-lent.nl'    )                                         ,
('param_from_mail'        ,true              ,'2000-07-01 08:15','2099-01-01 00:00','verzendadres'         ,'Standaard verzend mail adres'                                                        ,'bestuur@pluumke-lent.nl'       )                                         ,
('param_banknr'           ,true              ,'2000-07-01 08:15','2099-01-01 00:00','rekeningnr'           ,'Bankrekeningnummer'                                                                  ,'NL57 RABO 0127999841'          )                                         ,
('param_treasurer'        ,true              ,'2000-07-01 08:15','2099-01-01 00:00','naam penningsmeester' ,'Naam penningsmeester'                                                                ,'Anouk Verbeek'                 )                                         ,
('param_finance_emails'   ,true              ,'2000-07-01 08:15','2099-01-01 00:00','emails financien'     ,'emails gescheiden met ; die mail krijgen over financiële zaken zoals uitschrijvingen','penningmeester@xlrit.local;rikken@xlrit.local'                 ),
('param_pay_part_of_years',true              ,'2000-01-01 08:15','2199-01-01 00:00','deel van jaarbetaling','ja = lid betaalt enkel voor maanden dat hij lid was.'                                ,'ja'                            )                                         ,
('param_templ_fldr'       ,false             ,'2000-01-01 08:15','2199-01-01 00:00','templates folder'     ,'Folder waar document templates/sjablonen staan'                                      ,'templates/pluumke'             );

-- MULTI LINE VALUES
INSERT INTO LA_PARAMETER
(id_                   ,is_safe_to_change_,start_            ,end_              ,name_                 ,description_                      ,value_) VALUES
('factuurmail_template',true              ,'2000-01-01 08:15','2199-01-01 00:00','factuurmail template','template voor reguliere factuurmails.',
'Beste @VOORNAAM_BEHEERDER,' || '
' || '
Hierbij ontvangt je factuur omtrent @OMSCHRIJVING_FACTUUR. Het totaalbedrag hiervoor bedraagt <b> @TOTAALBEDRAG. </b> @OPMERKINGEN_FACTUUR' || '
' || '
Ik verzoek je vriendelijk dit bedrag over te maken op:
<b> bankrekening: </b> @BANKREKENING_VERENIGING.
<b> O.v.v. </b> het factuurnummer' || '
' || '
Met vriendelijke groet,
@NAAM_PENNINGEMEESTER
@NAAM_ORGANISATIE' ),

('losse_factuur_template',true              ,'2000-01-01 08:15','2199-01-01 00:00','losse factuurmail template','template voor losse factuurmails.',
'Beste @VOORNAAM_LID,' || '
' || '
Hierbij ontvangt je factuur omtrent @OMSCHRIJVING_FACTUUR.
@FACTUUR_REGELS_TABEL
Het totaalbedrag hiervoor bedraagt @TOTAALBEDRAG. @OPMERKINGEN_FACTUUR' || '
' || '
Ik verzoek je vriendelijk dit bedrag over te maken op:
<b> bankrekening: </b> @BANKREKENING_VERENIGING.
<b> O.v.v. </b> het factuurnummer' || '
' || '
Met vriendelijke groet,
@NAAM_PENNINGEMEESTER
@NAAM_ORGANISATIE' ),

('beeindiging_mail_template',true              ,'2000-01-01 08:15','2199-01-01 00:00','beeindiging mail template','template voor mail waarmee einde lidmaatschap wordt bevestigd',
'Beste @VOORNAAM_LID,' || '
' || '
Hierbij bevestigen we de beëindiging van je lidmaatschap met nummer @LID_NUMMER per @EINDE_LIDMAATSCHAP.
Uiteraard ben je altijd welkom om weer terug te komen. Stuur in dat geval gerust een mailtje.' || '
' || '
Met vriendelijke groet en hopelijk tot ziens,
@NAAM_ORGANISATIE' );


INSERT INTO LA_ABONNEMENT
(ID_          ,TITEL_                ) VALUES
('abonnement1','Pluumke lidmaatschap'           );

INSERT INTO LA_ABONNEMENT_VERSIE
(ID_         ,ABONNEMENT_ID_,START_                  ,EINDE_                  ,EENMALIG_BEDRAG_,JAARBEDRAG_TOT_18_,JAARBEDRAG_) VALUES
('ab_versie1','abonnement1' ,'1970-01-01 00:00:00+00','2100-01-01 00:00:00+00',17.50           ,168.0             ,240.0                 );
