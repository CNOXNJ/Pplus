000100*& DOS 01
000200*01  LIC37-RECORD-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800* ENH1.5    12/02       8422  DATA INTEGRITY                     *
000900* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
001000*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001100*                       MODULE OTXOLI1                           * PP0810
001200*=================================================================
001300     05  LICENSE-SEGMENT-KEY.
001400         10  COMPANY-CODE                   PIC X(3).
001500         10  AGENT-ID                       PIC X(10).
001600         10  STATE-CODE                     PIC X(3).
001700         10  LICENSE-TYPE                   PIC X.
001800         10  STATUTORY-COMPANY-CODE         PIC X(3).
001900         10  LICENSE-NUMBER                 PIC X(15).
002000     05  LICENSE-DATA.
002100         10  LICENSE-EFFECTIVE-DATE.
002200             15  LICENSE-EFF-YYYY           PIC 9(4).
002300             15  LICENSE-EFF-MM             PIC 9(2).
002400             15  LICENSE-EFF-DD             PIC 9(2).
002500         10  LICENSE-EFFECTIVE-DATE-R       REDEFINES
002600             LICENSE-EFFECTIVE-DATE         PIC 9(8).
002700         10  TERMINATION-DATE.
002800             15  TERMINATION-YYYY           PIC 9(4).
002900             15  TERMINATION-MM             PIC 9(2).
003000             15  TERMINATION-DD             PIC 9(2).
003100         10  TERMINATION-DATE-R             REDEFINES
003200             TERMINATION-DATE               PIC 9(8).
003300         10  TERMINATION-DATE-A             REDEFINES
003400             TERMINATION-DATE               PIC X(8).
003500         10  LAST-CHANGE-OPERATOR           PIC X(8).
003600         10  LAST-CHANGE-DATE.
003700             15  LAST-CHANGE-YYYY           PIC 9(4).
003800             15  LAST-CHANGE-MM             PIC 9(2).
003900             15  LAST-CHANGE-DD             PIC 9(2).
004000         10  LAST-CHANGE-DATE-R             REDEFINES
004100             LAST-CHANGE-DATE               PIC 9(8).
004200        10  LAST-STATUS-CHANGE-DATE.
004300            15  LAST-STATUS-CHANGE-YYYY    PIC 9(4).
004400            15  LAST-STATUS-CHANGE-MM      PIC 9(2).
004500            15  LAST-STATUS-CHANGE-DD      PIC 9(2).
004600         10  LAST-STATUS-CHANGE-DATE-R      REDEFINES
004700             LAST-STATUS-CHANGE-DATE        PIC 9(8).
004800         10  LIC-RENEWAL-DATE.
004900             15  LIC-RENEWAL-YYYY           PIC 9(4).
005000             15  LIC-RENEWAL-MM             PIC 9(2).
005100             15  LIC-RENEWAL-DD             PIC 9(2).
005200         10  LIC-RENEWAL-DATE-R             REDEFINES
005300             LIC-RENEWAL-DATE               PIC 9(8).
005400         10  LIC-RENEWAL-DURATION           PIC 99.
005500         10  LICENSE-STATUS                 PIC X.
005600         10  PRIOR-STATUS                   PIC X.
005700         10  CORPORATE-AGENT-ID             PIC X(10).
005800         10  TERMINATION-REASON             PIC X(2).
005900         10  COUNTRY-CODE                   PIC X(2).
006000         10  RESIDENT-IND                   PIC X.
006100         10  CONTINUING-EDUCATION-CODE      PIC X.
006200         10  NASD-SERIES-CODE               PIC 9(2).
006300         10  NASD-SERIES-CODE-REDEF         REDEFINES
006400             NASD-SERIES-CODE               PIC X(2).
006500         10  USER-AREA-1                    PIC X(60).
006600         10  USER-AREA-2                    PIC X(60).
006700         10  COUNTY-IND                     PIC X.
006800         10  RENEWAL-COMPANY-CODE           PIC X(3).
006900         10  NLICENSE-EFFECTIVE-DATE.
007000             15  NLICENSE-EFF-YYYY          PIC 9(4).
007100             15  NLICENSE-EFF-MM            PIC 9(2).
007200             15  NLICENSE-EFF-DD            PIC 9(2).
007300         10  NLICENS-EFFECTIVE-DATE-R       REDEFINES
007400             NLICENSE-EFFECTIVE-DATE        PIC 9(8).
007500         10  NTERMINATION-DATE.
007600             15  NTERMINATION-YYYY          PIC 9(4).
007700             15  NTERMINATION-MM            PIC 9(2).
007800             15  NTERMINATION-DD            PIC 9(2).
007900         10  NTERMINATION-DATE-R            REDEFINES
008000             NTERMINATION-DATE              PIC 9(8).
008100         10  NTERMINATION-DATE-A            REDEFINES
008200             NTERMINATION-DATE              PIC X(8).
008300         10  NLIC-RENEWAL-DATE.
008400             15  NLIC-RENEWAL-YYYY          PIC 9(4).
008500             15  NLIC-RENEWAL-MM            PIC 9(2).
008600             15  NLIC-RENEWAL-DD            PIC 9(2).
008700         10  NLIC-RENEWAL-DATE-R            REDEFINES
008800             NLIC-RENEWAL-DATE              PIC 9(8).
008900         10  NLIC-RENEWAL-DURATION          PIC 99.
009000         10  NLICENSE-STATUS                PIC X.
009100         10  NPRIOR-STATUS                  PIC X.
009200         10  TIME-STAMP                     PIC X(26).            ENH1.5
009300         10  PAYEE-SUFIX                    PIC X(01).
009400         10  CTY-STRM-DATA OCCURS 99 TIMES.
009500             15 ACTION-CODE                 PIC X.
009600             15 COUNTY-CODE                 PIC X(6).
009700             15 COUNTY-LICN-STATUS          PIC X.
009800             15 COUNTY-LICN-EFF-DATE.
009900                20  COUNTY-LICN-EFF-YEAR    PIC 9(04).
010000                20  COUNTY-LICN-EFF-MONTH   PIC 99.
010100                20  COUNTY-LICN-EFF-DAY     PIC 99.
010200             15 COUNTY-LICN-TERM-DATE.
010300                20  COUNTY-LICN-TERM-YEAR   PIC 9(04).
010400                20  COUNTY-LICN-TERM-MONTH  PIC 99.
010500                20  COUNTY-LICN-TERM-DAY    PIC 99.
010600             15 COUNTY-LICN-TERM-REASON     PIC X(2).
010700             15 CTY-LIC-TIME-STAMP          PIC X(26).            ENH1.5
