insert into USERS (full_name,email, password, enabled)
values ('Admin','admin@creditsafe.uk', '$2a$12$Len6kj/T1aWoyiHFRD3IS.oqn8F4cb1OzKUsY.ku9WRy.cLdAFbkq', true);
insert into USERS (full_name,email, password, enabled)
values ('Zafar Musayev','zmusayev@creditsafe.uk', '$2a$12$Len6kj/T1aWoyiHFRD3IS.oqn8F4cb1OzKUsY.ku9WRy.cLdAFbkq', true);
insert into USERS (full_name,email, password, enabled)
values ('Emil Tahirli','etahirli@creditsafe.uk', '$2a$12$Len6kj/T1aWoyiHFRD3IS.oqn8F4cb1OzKUsY.ku9WRy.cLdAFbkq', true);
insert into USERS (full_name,email, password, enabled)
values ('Bahadur Guliyev','bahadurg@creditsafe.uk', '$2a$12$Len6kj/T1aWoyiHFRD3IS.oqn8F4cb1OzKUsY.ku9WRy.cLdAFbkq', true);
insert into USERS (full_name,email, password, enabled)
values ('Fakhri Mustafayev','fakhrim@creditsafe.uk', '$2a$12$Len6kj/T1aWoyiHFRD3IS.oqn8F4cb1OzKUsY.ku9WRy.cLdAFbkq', true);
insert into USERS (full_name,email, password, enabled)
values ('Ali Dede','dedeali@creditsafe.uk', '$2a$12$Len6kj/T1aWoyiHFRD3IS.oqn8F4cb1OzKUsY.ku9WRy.cLdAFbkq', true);
insert into USERS (full_name,email, password, enabled)
values ('Ian Cooper','ianc@creditsafe.uk', '$2a$12$Len6kj/T1aWoyiHFRD3IS.oqn8F4cb1OzKUsY.ku9WRy.cLdAFbkq', true);
insert into USERS (full_name,email, password, enabled)
values ('Louise Knight','louisek@creditsafe.uk', '$2a$12$Len6kj/T1aWoyiHFRD3IS.oqn8F4cb1OzKUsY.ku9WRy.cLdAFbkq', true);
insert into USERS (full_name,email, password, enabled)
values ('Nitesh Kumar','niteshk@creditsafe.uk', '$2a$12$Len6kj/T1aWoyiHFRD3IS.oqn8F4cb1OzKUsY.ku9WRy.cLdAFbkq', true);
insert into USERS (full_name,email, password, enabled)
values ('Arunima Chaudhary','chaudarya@creditsafe.uk', '$2a$12$Len6kj/T1aWoyiHFRD3IS.oqn8F4cb1OzKUsY.ku9WRy.cLdAFbkq', true);


insert into ROLES (role_id, name)
values (1, 'ADMIN');
insert into ROLES (role_id, name)
values (2, 'USER');

insert into USERS_ROLES (email, role_id)
values ('admin@creditsafe.uk', 1);
insert into USERS_ROLES (email, role_id)
values ('admin@creditsafe.uk', 2);
insert into USERS_ROLES (email, role_id)
values ('zmusayev@creditsafe.uk', 2);
insert into USERS_ROLES (email, role_id)
values ('etahirli@creditsafe.uk', 2);
insert into USERS_ROLES (email, role_id)
values ('bahadurg@creditsafe.uk', 2);
insert into USERS_ROLES (email, role_id)
values ('fakhrim@creditsafe.uk', 2);
insert into USERS_ROLES (email, role_id)
values ('dedeali@creditsafe.uk', 2);
insert into USERS_ROLES (email, role_id)
values ('ianc@creditsafe.uk', 2);
insert into USERS_ROLES (email, role_id)
values ('louisek@creditsafe.uk', 2);
insert into USERS_ROLES (email, role_id)
values ('niteshk@creditsafe.uk', 2);
insert into USERS_ROLES (email, role_id)
values ('chaudarya@creditsafe.uk', 2);
--
-- -- Dart Statistics
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (2, 'Dart', 2, 3); -- Zafar Musayev
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (3, 'Dart', 4, 1); -- Emil Tahirli
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (4, 'Dart', 6, 2); -- Bahadur Guliyev
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (5, 'Dart', 3, 3); -- Fakhri Mustafayev
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (6, 'Dart', 1, 5); -- Ali Dede
--
-- -- Pool Statistics
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (7, 'Pool', 3, 4); -- Ian Cooper
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (8, 'Pool', 6, 2); -- Louise Knight
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (9, 'Pool', 7, 1); -- Nitesh Kumar
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (10, 'Pool', 4, 4); -- Arunima Chaudhary
--
-- -- Table Tennis Statistics
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (2, 'Table Tennis', 4, 5); -- Zafar Musayev
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (3, 'Table Tennis', 7, 2); -- Emil Tahirli
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (4, 'Table Tennis', 9, 1); -- Bahadur Guliyev
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (5, 'Table Tennis', 5, 3); -- Fakhri Mustafayev
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (6, 'Table Tennis', 3, 5); -- Ali Dede
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (7, 'Table Tennis', 6, 4); -- Ian Cooper
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (8, 'Table Tennis', 8, 2); -- Louise Knight
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (9, 'Table Tennis', 6, 3); -- Nitesh Kumar
-- insert into USER_STATS (user_id, sport_name, win_count, loss_count)
-- values (10, 'Table Tennis', 10, 4); -- Arunima Chaudhary

-- Dart Statistics
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (2, 'Dart', 0, 0); -- Zafar Musayev
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (3, 'Dart', 0, 0); -- Emil Tahirli
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (4, 'Dart', 0, 0); -- Bahadur Guliyev
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (5, 'Dart', 0, 0); -- Fakhri Mustafayev
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (6, 'Dart', 0, 0); -- Ali Dede

-- Pool Statistics
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (7, 'Pool', 0, 0); -- Ian Cooper
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (8, 'Pool', 0, 0); -- Louise Knight
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (9, 'Pool', 0, 0); -- Nitesh Kumar
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (10, 'Pool', 0, 0); -- Arunima Chaudhary

-- Table Tennis Statistics
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (2, 'Table Tennis', 0, 0); -- Zafar Musayev
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (3, 'Table Tennis', 0, 0); -- Emil Tahirli
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (4, 'Table Tennis', 0, 0); -- Bahadur Guliyev
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (5, 'Table Tennis', 0, 0); -- Fakhri Mustafayev
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (6, 'Table Tennis', 0, 0); -- Ali Dede
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (7, 'Table Tennis', 0, 0); -- Ian Cooper
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (8, 'Table Tennis', 0, 0); -- Louise Knight
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (9, 'Table Tennis', 0, 0); -- Nitesh Kumar
insert into USER_STATS (user_id, sport_name, win_count, loss_count)
values (10, 'Table Tennis', 0, 0); -- Arunima Chaudhary
--
-- -- Dart Fixtures (Excluding Admin)
-- insert into FIXTURES (user1_id, user2_id, sport_name, player1_score, player2_score, is_finished)
-- values (3, 4, 'Dart', 7, 9, true); -- Zafar vs Emil
-- insert into FIXTURES (user1_id, user2_id, sport_name, player1_score, player2_score, is_finished)
-- values (5, 6, 'Dart', 12, 8, true); -- Bahadur vs Fakhri
-- insert into FIXTURES (user1_id, user2_id, sport_name, player1_score, player2_score, is_finished)
-- values (7, 8, 'Dart', 6, 10, true); -- Ali vs Ian
--
-- -- Pool Fixtures (Excluding Admin)
-- insert into FIXTURES (user1_id, user2_id, sport_name, player1_score, player2_score, is_finished)
-- values (2, 3, 'Pool', 8, 5, true); -- User vs Zafar
-- insert into FIXTURES (user1_id, user2_id, sport_name, player1_score, player2_score, is_finished)
-- values (4, 5, 'Pool', 9, 7, true); -- Emil vs Bahadur
-- insert into FIXTURES (user1_id, user2_id, sport_name, player1_score, player2_score, is_finished)
-- values (6, 7, 'Pool', 10, 6, true); -- Fakhri vs Ali
--
-- -- Table Tennis Fixtures (Excluding Admin)
-- insert into FIXTURES (user1_id, user2_id, sport_name, player1_score, player2_score, is_finished)
-- values (8, 9, 'Table Tennis', 10, 8, true); -- Ian vs Louise
-- insert into FIXTURES (user1_id, user2_id, sport_name, player1_score, player2_score, is_finished)
-- values (10, 11, 'Table Tennis', 13, 9, true); -- Nitesh vs Arunima
-- insert into FIXTURES (user1_id, user2_id, sport_name, player1_score, player2_score, is_finished)
-- values (2, 7, 'Table Tennis', 6, 7, true); -- User vs Ali


INSERT INTO CONTACT_US (name, email, tel_number, status)
VALUES ('Julietta', 'julietta@creditsafe.uk', '1234567890', 'Pending');

INSERT INTO CONTACT_US (name, email, tel_number, status)
VALUES ('Burak Doman', 'DumanB@creditsafe.uk', '9876543210', 'Pending');

INSERT INTO feedback (name, email, feedback_text, approved)
VALUES
    ('Alice Johnson', 'alice.johnson@example.com', 'Great service, very happy with the experience.', false),
    ('Bob Smith', 'bob.smith@example.com', 'The app is easy to use, but I would like more features.', false),
    ('Carol Lee', 'carol.lee@example.com', 'Support team was very helpful and quick to respond.', false);



INSERT INTO game_rules (game_name, rules)
VALUES
    ('Dart', ' Objective: The aim is to reduce your score from 301 to exactly zero.');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Dart', ' Throwing: Each player throws three darts per turn. Players determine who goes first by throwing a single dart – closest to bull wins.');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Dart', ' Scoring: Points are scored by hitting various sections of the dartboard. The outer ring doubles the score of that section, and the inner ring triples it. Hitting the bullseye scores 50 points, and the outer bull scores 25.');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Dart', ' Finishing: To win, you must reach exactly zero by ending with a double (a dart that lands in the outer ring of a number) or a bullseye. If you score more than needed or fail to end on a double, your score for that turn is voided, and you try again on your next turn.');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Dart', ' Turns: Players alternate turns, throwing three darts each time until one player reaches exactly zero.');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Table Tennis', ' Coin toss: Whoever wins the coin toss decides whether to serve first or choose a side of the table.');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Table Tennis', ' Service: A coin toss will determine who serves first. The game then starts with a serve. The server must toss the ball and strike it so it bounces once on their side and once on the opponent''s side. If the ball touches the net but still lands on the opponent’s side, the serve is replayed without penalty (this is called a "let").');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Table Tennis', ' Scoring: A point is scored after each ball is put into play. Points can be scored by the receiver if the server fails to make a correct service or return. Conversely, the server scores if the receiver fails to return the ball correctly. The rally continues until one player fails to return the ball according to the rules.');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Table Tennis', ' Game Play: The standard game in competitive table tennis is played to 11 points. However, a player must win by at least a 2-point margin. If the score ties at 10-10, play continues until one player gains a 2-point lead. In a 10-10 situation, the next point will be an advantage point which is then lost if leveled (i.e., the score goes back to 10-10). When 2 consecutive points are scored, the final score becomes 12-10.');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Table Tennis', ' Match Format: Individual Matches: A match is best of 3 games. This means the first player to win 2 games wins the match. The players should swap sides after every game played. 6. Service Alternation: Players alternate serving every two points. In the event of a 10-10 tie, service alternates after every point.');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Pool', ' Get your table ready and set up your pack by following the pattern of red and yellow balls from the diagram.');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Pool', ' The first player places the white ball behind the line and aims at the pack. A minimum of four balls must hit a cushion otherwise it’s a foul!');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Pool', ' The first player to hit any color, legally, into one of the pockets, takes that color for the game. The other player, well, takes the other color obviously.');

INSERT INTO game_rules (game_name, rules)
VALUES
    ('Pool', ' Pot a ball and you get another go. Miss and it’s your opponent’s turn. Clear all your colors and it’s then just a matter of potting the black eight-ball to claim victory.');
