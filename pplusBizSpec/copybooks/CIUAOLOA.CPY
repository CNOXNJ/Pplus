000100*& DOS 01
000200*01  LICENSE-LOA-SEGMENT.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION         *
000700*  ENH905  XXXX   2008            LICENSING AND APPOINTMENTS     *
000800*================================================================*
000900     05  LICENSE-LOA-KEY.
001000         10  MSTR-COMPANY-CODE    PIC X(3).
001100         10  MSTR-AGENT-ID        PIC X(10).
001200         10  STATE-CODE           PIC X(3).
001300         10  LICENSE-TYPE         PIC X.
001400             88  FIRM-LICENSE          VALUE 'F'.
001500             88  SUBSIDIARY-LICENSE    VALUE 'S'.
001600             88  INDIVIDUAL-LICENSE    VALUE 'I'.
001700             88  INDIVIDUAL-BROKER-LICENSE
001800                                           VALUE 'B' .
001900             88  CORPORATE-BROKER-LICENSE
002000                                           VALUE 'C'.
002100             88  INDIVIDUAL-GA             VALUE 'G'.
002200             88  CORPORATE-GA              VALUE 'H'.
002900         10  LICENSE-LOA                   PIC X(3).
003100         10  LIC-LOA-TERM-DATE.
003200             15  LIC-LOA-TERM-YYYY         PIC 9(4).
003300             15  LIC-LOA-TERM-MM           PIC 9(2).
003400             15  LIC-LOA-TERM-DD           PIC 9(2).
003500         10  LICENSE-LOA-TERM-DATE-R REDEFINES
003600             LIC-LOA-TERM-DATE         PIC 9(8).
003000     05  LICENSE-LOA-SEGMENT-DATA.
002300         10  LIC-LOA-EFF-DATE.
002400             15  LIC-LOA-EFF-YYYY          PIC 9(4).
002500             15  LIC-LOA-EFF-MM            PIC 9(2).
002600             15  LIC-LOA-EFF-DD            PIC 9(2).
002700         10  LIC-LOA-EFF-DATE-R REDEFINES
002800             LIC-LOA-EFF-DATE              PIC 9(8).
003700         10  LAST-CHANGE-OPERATOR          PIC X(8).
003800         10  LAST-CHANGE-DATE.
003900             15  LAST-CHANGE-YYYY          PIC 9(4).
004000             15  LAST-CHANGE-MM            PIC 9(2).
004100             15  LAST-CHANGE-DD            PIC 9(2).
004200         10  LAST-CHANGE-DATE-R REDEFINES
004300             LAST-CHANGE-DATE              PIC 9(8).
004400         10  LICENSE-LOA-STATUS            PIC X.
004500             88  VALID-LIC-LOA-STATUS      VALUE 'P' 'A' 'T'.
004600             88  PENDING-STATUS            VALUE 'P'.
004700             88  ACTIVE-STATUS             VALUE 'A'.
004800             88  TERMINATED-STATUS         VALUE 'T'.
004900         10  LOA-TERM-REASON               PIC X(2).
005000         10  USER-AREA                     PIC X(60).
005100         10  TIME-STAMP                    PIC X(26).
