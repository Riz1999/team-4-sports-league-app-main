DROP PROCEDURE IF EXISTS fixture_for_dart;
DROP PROCEDURE IF EXISTS fixture_for_tennis;
DROP PROCEDURE IF EXISTS fixture_for_pool;
DELIMITER $$
CREATE PROCEDURE fixture_for_dart()
BEGIN
    DECLARE games_to_create INT;
    DECLARE u1 INT;
    DECLARE u2 INT;
    DECLARE safety_counter INT DEFAULT 0;

    SET games_to_create = (SELECT COUNT(*)
                           FROM USER_STATS
                           WHERE sport_name = 'Dart') * 5;

    WHILE games_to_create > 0 AND safety_counter < 1000 DO
            SET safety_counter = safety_counter + 1;

SELECT user_id INTO u1
FROM USER_STATS
WHERE sport_name = 'Dart'
  AND (
          SELECT COUNT(*)
          FROM FIXTURES
          WHERE (user1_id = USER_STATS.user_id OR user2_id = USER_STATS.user_id)
            AND sport_name = 'Dart'
      ) < 3
ORDER BY RAND()
    LIMIT 1;

SELECT user_id INTO u2
FROM USER_STATS
WHERE sport_name = 'Dart'
  AND user_id != u1
              AND (
                      SELECT COUNT(*)
                      FROM FIXTURES
                      WHERE (user1_id = USER_STATS.user_id OR user2_id = USER_STATS.user_id)
                        AND sport_name = 'Dart'
                  ) < 3
ORDER BY RAND()
    LIMIT 1;

IF u1 IS NOT NULL AND u2 IS NOT NULL
                AND u1 != u2
                AND NOT EXISTS (
                    SELECT 1
                    FROM FIXTURES
                    WHERE (user1_id = u1 AND user2_id = u2 AND sport_name = 'Dart')
                       OR (user1_id = u2 AND user2_id = u1 AND sport_name = 'Dart')
                ) THEN
                INSERT INTO FIXTURES (user1_id, user2_id, sport_name, is_finished)
                VALUES (u1, u2, 'Dart', FALSE);

                SET games_to_create = games_to_create - 1;
END IF;
END WHILE;
END$$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE fixture_for_tennis()
BEGIN
    DECLARE games_to_create INT;
    DECLARE u1 INT;
    DECLARE u2 INT;
    DECLARE safety_counter INT DEFAULT 0;
    SET games_to_create = (SELECT COUNT(*)
                           FROM USER_STATS
                           WHERE sport_name = 'Table Tennis') * 5;

    WHILE games_to_create > 0 AND safety_counter < 1000 DO
            SET safety_counter = safety_counter + 1;

SELECT user_id INTO u1
FROM USER_STATS
WHERE sport_name = 'Table Tennis'
  AND (
          SELECT COUNT(*)
          FROM FIXTURES
          WHERE (user1_id = USER_STATS.user_id OR user2_id = USER_STATS.user_id)
            AND sport_name = 'Table Tennis'
      ) < 10
ORDER BY RAND()
    LIMIT 1;

SELECT user_id INTO u2
FROM USER_STATS
WHERE sport_name = 'Table Tennis'
  AND user_id != u1
              AND (
                      SELECT COUNT(*)
                      FROM FIXTURES
                      WHERE (user1_id = USER_STATS.user_id OR user2_id = USER_STATS.user_id)
                        AND sport_name = 'Table Tennis'
                  ) < 10
ORDER BY RAND()
    LIMIT 1;

IF u1 IS NOT NULL AND u2 IS NOT NULL
                AND u1 != u2
                AND NOT EXISTS (
                    SELECT 1
                    FROM FIXTURES
                    WHERE (user1_id = u1 AND user2_id = u2 AND sport_name = 'Table Tennis')
                       OR (user1_id = u2 AND user2_id = u1 AND sport_name = 'Table Tennis')
                ) THEN
                -- Insert the fixture
                INSERT INTO FIXTURES (user1_id, user2_id, sport_name, is_finished)
                VALUES (u1, u2, 'Table Tennis', FALSE);

                -- Decrease the number of games to create
                SET games_to_create = games_to_create - 1;
END IF;
END WHILE;
END$$

DELIMITER ;

DELIMITER $$
CREATE PROCEDURE fixture_for_pool()
BEGIN
    DECLARE games_to_create INT;
    DECLARE u1 INT;
    DECLARE u2 INT;
    DECLARE safety_counter INT DEFAULT 0;

    SET games_to_create = (SELECT COUNT(*)
                           FROM USER_STATS
                           WHERE sport_name = 'Pool') * 5;

    WHILE games_to_create > 0 AND safety_counter < 1000 DO
            SET safety_counter = safety_counter + 1;

SELECT user_id INTO u1
FROM USER_STATS
WHERE sport_name = 'Pool'
  AND (
          SELECT COUNT(*)
          FROM FIXTURES
          WHERE (user1_id = USER_STATS.user_id OR user2_id = USER_STATS.user_id)
            AND sport_name = 'Pool'
      ) < 10
ORDER BY RAND()
    LIMIT 1;

SELECT user_id INTO u2
FROM USER_STATS
WHERE sport_name = 'Pool'
  AND user_id != u1
              AND (
                      SELECT COUNT(*)
                      FROM FIXTURES
                      WHERE (user1_id = USER_STATS.user_id OR user2_id = USER_STATS.user_id)
                        AND sport_name = 'Pool'
                  ) < 10
ORDER BY RAND()
    LIMIT 1;

IF u1 IS NOT NULL AND u2 IS NOT NULL
                AND u1 != u2
                AND NOT EXISTS (
                    SELECT 1
                    FROM FIXTURES
                    WHERE (user1_id = u1 AND user2_id = u2 AND sport_name = 'Pool')
                       OR (user1_id = u2 AND user2_id = u1 AND sport_name = 'Pool')
                ) THEN
                INSERT INTO FIXTURES (user1_id, user2_id, sport_name, is_finished)
                VALUES (u1, u2, 'Pool', FALSE);

                SET games_to_create = games_to_create - 1;
END IF;
END WHILE;
END$$

DELIMITER ;

CALL fixture_for_dart();
CALL fixture_for_pool();
CALL fixture_for_tennis();