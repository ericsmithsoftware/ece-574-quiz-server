--SCHEMA START
DROP TABLE IF EXISTS QUESTION;
DROP TABLE IF EXISTS TOPIC;

CREATE TABLE TOPIC (
  ID INT AUTO_INCREMENT NOT NULL,
  NAME VARCHAR2(30) NOT NULL
);
ALTER TABLE TOPIC ADD PRIMARY KEY (ID);
CREATE UNIQUE INDEX unique_topic ON TOPIC(NAME);

CREATE TABLE QUESTION (
  QUESTION VARCHAR2(250) NOT NULL,
  CHOICE_ONE VARCHAR2(250) NOT NULL,
  CHOICE_TWO VARCHAR2(250) NOT NULL,
  CHOICE_THREE VARCHAR2(250) NOT NULL,
  CHOICE_FOUR VARCHAR2(250) NOT NULL,
  ANSWER VARCHAR2(250) NOT NULL,
  TOPIC VARCHAR2(30) NOT NULL
);

ALTER TABLE QUESTION ADD PRIMARY KEY (QUESTION, TOPIC);
ALTER TABLE QUESTION ADD FOREIGN KEY (TOPIC) REFERENCES TOPIC(NAME);
CREATE UNIQUE INDEX unique_constraint ON QUESTION(QUESTION, TOPIC);

INSERT INTO TOPIC (NAME) VALUES ('Football');
INSERT INTO TOPIC (NAME) VALUES ('History');
INSERT INTO TOPIC (NAME) VALUES ('Culture');

--Questions: HISTORY topic
INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('History', 'What year was the UM-Dearborn established?', '1800', '1924', '1964', '1959', '1959');
/*INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('History', 'What year was the UM-Dearborn established?', '1800', '1924', '1964', '1959', '1959');
INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('History', 'What year was the UM-Dearborn established?', '1800', '1924', '1964', '1959', '1959');
INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('History', 'What year was the UM-Dearborn established?', '1800', '1924', '1964', '1959', '1959');
INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('History', 'What year was the UM-Dearborn established?', '1800', '1924', '1964', '1959', '1959');
*/
--Questions: Culture TOPIC
INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('Culture', 'What are the UM colors?', 'Navy and Gold', 'Blue and Maize', 'Grey and Scarlet', '1959', 'Navy and Maize');

--Questions: Football TOPIC
INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('Football',
     'Who is the winningest coach in Michigan football history?',
     'Lloyd Carr', 'Fritz Crisler', 'Bennie Oosterbaan', 'Bo Schembechler',
     'Bo Schembechler');

INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('Football',
     'Which one of the following Wolverines did NOT win the Heisman Trophy?',
     'Tom Brady', 'Tom Harmon', 'Desmond Howard', 'Charles Woodson',
     'Tom Brady');

INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('Football',
     'Who is Michigan’s career leader in passing yards?',
     'Elvis Grbac', 'Brian Griese', 'Chad Henne', 'John Navarre',
     'Chad Henne');

INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('Football',
     'Who is Michigan’s career leader in rushing yards?',
     'Mike Hart', 'Denard Robinson', 'Anthony Thomas', 'Tyrone Wheatley',
     'Mike Hart');

INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('Football',
     'Who is Michigan’s career leader in receiving yards?',
     'Anthony Carter', 'Braylon Edwards', 'Jeremy Gallon', 'Mario Manningham',
     'Braylon Edwards');

INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('Football',
     'Who is Michigan’s career leader in sacks?',
     'Taco Charlton', 'Brandon Graham', 'Mark Messner', 'LaMarr Woodley',
     'Mark Messner');

INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('Football',
     'Who is Michigan’s career leader in interceptions?',
     'Tom Curtis', 'Thom Darden', 'Leon Hall', 'Charles Woodson',
     'Tom Curtis');

INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('Football',
     'Who is Michigan’s career scoring leader?',
     'Quinn Nordin', 'Garrett Rivas', 'Tyrone Wheatley', 'Anthony Thomas',
     'Garrett Rivas');

INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('Football',
     'Who holds the Michigan record for passing yards in a single game?',
     'Todd Collins', 'Scott Dreisbach', 'Devin Gardener', 'Jake Rudock',
     'Devin Gardener');

INSERT INTO QUESTION (TOPIC, QUESTION, CHOICE_ONE, CHOICE_TWO, CHOICE_THREE, CHOICE_FOUR, ANSWER) VALUES
    ('Football',
     'Which team did Michigan beat 78-0 in 2016?',
     'Bowling Green', 'Maryland', 'Rutgers', 'Western Kentucky',
     'Rutgers');
