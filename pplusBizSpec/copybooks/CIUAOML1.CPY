000100*& DOS 01
000200*01  MAILING-LABEL-REQUEST-TRX.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810 Z001923 2/08  MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000900*                      USED AT THE FRONT END                     * PP0810
001000*================================================================*
001300     05  RDW-LENGTH                        PIC S9(04) COMP.
001400     05  FILLER                            PIC  X(02).
001500     05  TRX-COMMON-AREA-KEY.
001600         10  COMPANY-CODE                  PIC  X(03).
001700         10  POLICY-NUMBER                 PIC  X(15).
002100         10  AGENT-ID                      PIC  X(10).
002200         10  AGENT-PROFILE                 PIC  X(03).
002300         10  TRX-CODE                      PIC  X(04).
002400             88  MAILING-LABEL-REQUEST-TRX      VALUE  'CLA '.
002500         10  EFFECTIVE-DATE.
002600             15  EFFECTIVE-YYYY            PIC  9(04).
002700             15  EFFECTIVE-MM              PIC  9(02).
002800             15  EFFECTIVE-DD              PIC  9(02).
002900         10  ONLINE-DATE-TIME-STAMP.
003000             15  DATE-PROCESSED            PIC  9(07) COMP-3.
003100             15  TIME-PROCESSED            PIC  9(07) COMP-3.
003200         10  GROUP-PROCESS-INDICATOR       PIC  X(01).
003210             88  CLIENT-LEVEL              VALUE 'C' 'G'.
003211             88  GROUP-PLAN-LEVEL          VALUE 'G'.
003220             88  POLICY-LEVEL              VALUE 'P'.
003230         10  FILLER                        PIC  X(10).
003300     05  HEADER-INFO.
003400         10  ORIGINATOR-INFO.
003500             15  OPER-ID                   PIC  X(04).
003600             15  TERM-ID                   PIC  X(04).
003700             15  ORIGINATOR-CODE           PIC  X(08).
003800         10  ONLINE-DELETED-REVISED-IND    PIC  X(01).
003900             88  DELETED-TRANSACTION       VALUE 'D'.
004000             88  REVISED-TRANSACTION       VALUE 'R'.
004100         10  SORT-CLASS-CODE               PIC  9(01).
004200         10  SORT-SEQUENCE                 PIC  9(03).
004300         10  SORT-DATE.
004400             15  SORT-YYYY                 PIC  9(04).
004500             15  SORT-MM                   PIC  9(02).
004600             15  SORT-DD                   PIC  9(02).
004700         10  FILE-CODE                     PIC S9(5) COMP-3.
004800         10  PROCESS-DATE.
004900             15  PROCESS-YYYY              PIC  9(04).
005000             15  PROCESS-MM                PIC  9(02).
005100             15  PROCESS-DD                PIC  9(02).
005200         10  SYSTEM-SOURCE-CODE            PIC  X(02).
005300             88  ONLINE-TRX                VALUE 'OL'.
005400             88  VANTAGE-ONE               VALUE 'V1'.
005500             88  UNIVERSAL-LIFE            VALUE 'UL'.
005600         10  REVERSAL-CODE                 PIC X(01).
005700             88  REVERSAL-TRX      VALUE 'R'.
005710         10  REVERSAL-DATE.
005720             15  REVERSAL-YYYY             PIC  9(04).
005730             15  REVERSAL-MM               PIC  9(02).
005740             15  REVERSAL-DD               PIC  9(02).
005750         10  REVERSAL-FILE-CODE            PIC S9(5) COMP-3.
005800         10  SOURCE-OF-TRX-CODE            PIC  X.
005900             88  INTERNAL-REVERSAL         VALUE '1'.
006000             88  EXTERNAL-TRX              VALUE '2'.
006100             88  INTERNAL-TRX              VALUE '3'.
006200             88  REAPPLY-TRX               VALUE '4'.
006210         10  TRX-AMOUNT                    PIC S9(9)V99 COMP-3.
006220         10  ADMIN-SEQUENCE-NO             PIC S9(11)   COMP-3.
006230         10  COVERAGE-SEQUENCE-NO          PIC XX.
006240         10  EXPLODE-INDICATOR             PIC X.
006250         10  PRODUCT-CODE                  PIC XX.
006260             88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
006270                                              'A4'.
006280             88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
006290             88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
006300             88  UL-PRODUCT             VALUE 'U1' 'U2'.
006400             88  COMMISSION-PRODUCT     VALUE 'C1'.
006410         10  FILLER                        PIC X(5).
006420         10  CLIENT-CONTROL-NUMBER.
006430             15  SYSTEM-DATE.
006440                 20  SYSTEM-YEAR           PIC 9(2).
006450                 20  SYSTEM-MONTH          PIC 9(2).
006460                 20  SYSTEM-DAY            PIC 9(2).
006470             15  HOUR-AND-MINUTE           PIC 9(4).
006480             15  INTERN-EXTERN-IND         PIC X.
006490                 88  EXTERNAL-EXPL-TRX     VALUE 'E'.
006491                 88  INTERNAL-EXPL-TRX     VALUE 'I'.
006492             15  BATCH-CODE                PIC XX.
006493                 88  BASE-SYSTEM-BATCH     VALUE '01' THRU '99'.
006494             15  SEQUENCE-NO               PIC 9(5).
006495         10  CLIENT-ID-NUMBER              PIC X(15).
006496             10  ADMN-POST-NUMBER              PIC X(12).
006497*            10  FILLER                        PIC X(55).          PP0810
006498         10  PPLUS-TRX-COMMON-FETCH-DATA.                          PP0810
006499            15 ORIG-EFFECTIVE-DATE         PIC 9(08).              PP0810
006500            15 RECORD-TYPE                 PIC X(01).              PP0810
006501            15 ACTION-IND                  PIC X(01).              PP0810
006502            15 HISTORY-PROCESS-DATE        PIC 9(08).              PP0810
006503            15 PPLUS-FUTURE-USE            PIC X(37).              PP0810
006510         10  ERROR-AREA.
006600             15  ERROR-CODE                PIC  X(04)
006700                                           OCCURS 10 TIMES.
006710
006711
006712         10  FUND-NUMBER                   PIC X(03).
006713         10  FILLER                        PIC X(38).
006714
006715
006720     05  BROKER-DEALER-INFO.
006730         10  TRADE-PARTNER-ID-NUM          PIC X(20).
006740         10  CLEARINGHOUSE-NAME            PIC X(30).
006750         10  TRADE-PARTNER-CTL-NUM         PIC X(30).
006760         10  CLEARINGHOUSE-CTL-NUM         PIC X(30).
006770         10  DISTRIB-CUST-ACCT-NUM         PIC X(30).
006780         10  DISTRIB-TRX-ID-NUM            PIC X(30).
006790         10  APPLICATION-CTL-NUM           PIC X(20).
006791         10  FILLER-FUTURE-USE             PIC X(68).
006800     05  TRANSACTION-INFORMATION.
006900         10  ORIGINATOR-ID                 PIC X(8).
007000         10  STATE-CODE                    PIC X(3).
007100         10  DISTRIBUTION-OPTION           PIC X(1).
007200         10  AGENT-IND                     PIC X(1).
007300             88  AGENT-REQUEST               VALUE 'Y'.
007400         10  AGENCY-IND                    PIC X(1).
007500             88  AGENCY-REQUEST              VALUE 'Y'.
007600         10  ORDER-OPTION                  PIC X(1).
007700         10  NBR-OF-LABELS-R               PIC X(2).
               10  NBR-OF-LABELS REDEFINES
                   NBR-OF-LABELS-R               PIC 9(2).
007800         10  ACHIEVEMENT-CODE              PIC X(2).
007900         10  SET-PRINT-OPTION              PIC X(1).
008000         10  AGENT-AGENCY-STATUS           PIC X(1).
008100         10  ADDRESS-OPTION                PIC X(1).
008200         10  SELECT-AGENT-AGENCY-DATA OCCURS 72 TIMES.
008300             15  AGENT-AGENCY-ID           PIC X(10).
008400         10  FILLER                        PIC X(275).
