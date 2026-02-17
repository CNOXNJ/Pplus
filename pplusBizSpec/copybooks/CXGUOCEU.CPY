000100*& DOS 01
000200*01 CONTINUING-EDUCATION-SEGMENT-UPDATE-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH905   7962  2009  LICENSES AND APPOINTMENTS                 *
001100*================================================================*
001110   03  OLD-CEU-SEGMENT-KEY.
001120       05  OLD-MSTR-COMPANY-CODE    PIC X(3).
001130       05  OLD-MSTR-AGENT-ID        PIC X(10).
001200       05  OLD-STATE-CODE           PIC X(3).
002220       05  OLD-PRODUCT-TRAINING     PIC X(6).
002300       05  OLD-CEU-EFFECTIVE-DATE.
002400           10  OLD-CEU-EFF-YYYY     PIC 9(4).
002500           10  OLD-CEU-EFF-MM       PIC 9(2).
002600           10  OLD-CEU-EFF-DD       PIC 9(2).
002700       05  OLD-CEU-EFFECTIVE-DATE-R REDEFINES
002800           OLD-CEU-EFFECTIVE-DATE   PIC 9(8).
003000   03  CONTED-RECORD.           COPY CIUAOCEU.
