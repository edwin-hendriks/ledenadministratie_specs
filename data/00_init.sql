create sequence if not exists lid_nummer;
create sequence if not exists factuur_nummer;

INSERT INTO SYS_ROLE
(id_                    ,name_                  ,description_                          ,type_     ,active_) VALUES
('iedereen'             ,'iedereen'             ,'iedereen'                            ,'WORKFLOW',true)          ,
('any_user'             ,'any_user'             ,'iedere (normale) gebruiker'          ,'WORKFLOW',true)          ,
('user_admin'           ,'user_admin'           ,'gebruikersbeheerder'                 ,'WORKFLOW',true)          ,
('mail_admin'           ,'mail_admin'           ,'kan mails sturen vanuit het systeem' ,'WORKFLOW',true)          ,
('application_manager'  ,'application_manager'  ,'parameters van het systeem'          ,'WORKFLOW',true)          ,
('beheerder'            ,'beheerder'            ,'beheerder van één of meerdere leden' ,'WORKFLOW',true)          ,
('secretaris'           ,'secretaris'           ,'alle secretarissen van de vereniging','WORKFLOW',true)          ,
('evenement_coordinator','evenement_coordinator','de evenement coordinator'            ,'WORKFLOW',true)          ,
('penningmeester'       ,'penningmeester'       ,'de penning meester'                  ,'WORKFLOW',true)          ,
('leden_beheerder'      ,'leden_beheerder'      ,'algemene ledenbeheerder'             ,'WORKFLOW',true);

INSERT INTO SYS_USER 
(id_       ,username_ ,given_name_,family_name_,email_                ,password_) VALUES
('iedereen','iedereen','Ieder'    ,'Een'       ,'iedereen@xlrit.local','{noop}iedereen');

INSERT INTO SYS_ASSIGNMENT
(user_id_  ,role_id_) VALUES
('iedereen','iedereen');
