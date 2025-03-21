INSERT INTO players(
                    player_name
) VALUES ('Daan'),
         ('Alexandra'),
         ('Shaheer'),
         ('Deniss');
INSERT INTO game_sessions(
                        game_status, duration, player_id, winner)
VALUES (FALSE,3647,1,1),
       (TRUE,183,2,2),
       (FALSE,345,3,3),
       (FALSE,777,2,2);
INSERT INTO game_sessions(game_status, duration, player_id, winner) VALUES
       (FALSE,4,2,0);

INSERT INTO squares(
                   posx, posy, square_value)
VALUES (2,4,1),
       (5,7,1),
       (7,6,2),
       (3,2,1),
       (1,1,2),
       (5,4,1);
INSERT INTO boards(
                  game_id, square_id)
    VALUES(1,1),
          (1,2),
          (1,3),
          (2,4),
          (3,5),
          (3,6);
INSERT INTO turns(
                  game_id, duration
) VALUES (1,20),
         (1,42),
         (1,10),
         (2,7),
         (3,5),
         (3,3);

SELECT * FROM players;

/*
 More test data for moves
 */
 INSERT INTO turns(
                   game_id, duration
 ) VALUES(1,4),
         (1,12),
         (1,23),
         (1,1),
         (1,12),
         (1,8),
         (1,5),
         (1,10);

INSERT INTO turns(
                  game_id, duration
) VALUES (2,7),
         (2,7),
         (2,7),
         (2,7),
         (2,7),
         (2,7),
         (2,8),
         (2,8),
         (2,8),
         (2,8),
         (2,8),
         (2,8),
         (2,9),
         (2,9),
         (2,9),
         (2,9);
INSERT INTO game_sessions(game_status, duration, player_id, winner) VALUES(
                                                                           FALSE,10,4,4
                                                                          );
INSERT INTO turns(game_id, duration) VALUES (6,10);