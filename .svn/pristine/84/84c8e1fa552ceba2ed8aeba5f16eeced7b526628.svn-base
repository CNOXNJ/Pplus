000100*& DOS 01
000200*01  POLICY-CHANGE-TRX.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ALLMOD1 V216   7/15/02 ADDED STATE CD CHANGE FOR ALLSTATE POC  *
000900* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
001000*                      MID-TIER FUNCTIONALITY                    * REL2.4
001010* ESM062 Z000955 11/04 COMMISSION VARIABLES ENHANCEMENT          *
001020* ESM077 CT05991 01/06 INSURED LAST NAME CHANGE                  *
001030* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
001040*                      USED AT THE FRONT END                     * PP0810
001100*================================================================*
001300     05  COMMON-DATA-AREA.
001400         10  RDW-LENGTH                        PIC S9(04) COMP.
001500         10  FILLER                            PIC  X(02).
001600         10  TRX-COMMON-AREA-KEY.
001700             15  COMPANY-CODE                  PIC  X(03).
001800             15  POLICY-NUMBER                 PIC  X(15).
002000             15  AGENT-ID                      PIC  X(10).
002100             15  AGENT-PROFILE                 PIC  X(03).
002200             15  TRX-CODE                      PIC  X(04).
002300                 88  CONTRACT-CHANGE-TRX       VALUE 'LCI '.
002400             15  EFFECTIVE-DATE.
002500                 20  EFFECTIVE-YYYY            PIC  9(04).
002600                 20  EFFECTIVE-MM              PIC  9(02).
002700                 20  EFFECTIVE-DD              PIC  9(02).
002800             15  EFFECTIVE-DATE-R REDEFINES
002900                 EFFECTIVE-DATE                PIC  9(08).
003000             15  ONLINE-DATE-TIME-STAMP.
003100                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
003200                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
003300             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
003310                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
003311                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
003320                 88  POLICY-LEVEL              VALUE 'P'.
003330             15  FILLER                        PIC  X(10).
003400         10  HEADER-INFO.
003500             15  ORIGINATOR-INFO.
003600                 20  OPER-ID                   PIC  X(04).
003700                 20  TERM-ID                   PIC  X(04).
003800                 20  ORIGINATOR-CODE           PIC  X(08).
003900             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
004000                 88  DELETED-TRANSACTION       VALUE 'D'.
004100                 88  REVISED-TRANSACTION       VALUE 'R'.
004200             15  SORT-CLASS-CODE               PIC  9(01).
004300             15  SORT-SEQUENCE                 PIC  9(03).
004400             15  SORT-DATE.
004500                 20  SORT-YYYY                 PIC  9(04).
004600                 20  SORT-MM                   PIC  9(02).
004700                 20  SORT-DD                   PIC  9(02).
004800             15  FILE-CODE-X.
004810                 20  FILE-CODE                 PIC S9(5) COMP-3.
004900             15  PROCESS-DATE.
005000                 20  PROCESS-YYYY              PIC  9(04).
005100                 20  PROCESS-MM                PIC  9(02).
005200                 20  PROCESS-DD                PIC  9(02).
005300             15  SYSTEM-SOURCE-CODE            PIC  X(02).
005400                 88  VANTAGE-ONE               VALUE 'V1'.
005500             15  REVERSAL-CODE                 PIC X(01).
005600                 88  REVERSAL-TRX              VALUE 'R'.
005700                 88  REVERSED-TRX              VALUE 'S'.
005800             15  REVERSAL-DATE.
005900                 20  REVERSAL-YYYY             PIC  9(04).
006000                 20  REVERSAL-MM               PIC  9(02).
006100                 20  REVERSAL-DD               PIC  9(02).
006200             15  REVERSAL-FILE-CODE-X.
006210                 20  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
006300             15  SOURCE-OF-TRX-CODE            PIC  X.
006400                 88  INTERNAL-REVERSAL         VALUE '1'.
006500                 88  EXTERNAL-TRX              VALUE '2'.
006600                 88  INTERNAL-TRX              VALUE '3'.
006700                 88  REAPPLY-TRX               VALUE '4'.
006800             15  TRX-AMOUNT-X.
006810                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
006900             15  ADMIN-SEQUENCE-NO-X.
006901                 20  ADMIN-SEQUENCE-NO         PIC S9(11) COMP-3.
006910             15  COVERAGE-SEQUENCE-NO          PIC XX.
006920             15  EXPLODE-INDICATOR             PIC X.
006930             15  PRODUCT-CODE                  PIC XX.
006940                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
006950                                                  'A4'.
006960                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
006970                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
006980                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
006981                 88  COMMISSION-PRODUCT     VALUE 'C1'.
006990             15  FILLER                        PIC X(5).
006991             15  CLIENT-CONTROL-NUMBER.
006992                 20 SYSTEM-DATE.
006993                    25  SYSTEM-YEAR            PIC 9(2).
006994                    25  SYSTEM-MONTH           PIC 9(2).
006995                    25  SYSTEM-DAY             PIC 9(2).
006996                 20 HOUR-AND-MINUTE            PIC 9(4).
006997                 20 INTERN-EXTERN-IND          PIC X.
006998                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
006999                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
007000                 20 BATCH-CODE                 PIC XX.
007001                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
007002                 20  SEQUENCE-NO               PIC 9(5).
007003             15  CLIENT-ID-NUMBER              PIC X(15).
007004             15  ADMN-POST-NUMBER              PIC X(12).
007005*            15  FILLER                        PIC X(55).          PP0810
007006             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
007007                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
007008                 20 RECORD-TYPE                PIC X(01).          PP0810
007009                 20 ACTION-IND                 PIC X(01).          PP0810
007010                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
007011                 20 PPLUS-FUTURE-USE           PIC X(37).          PP0810
007020             15  ERROR-AREA.
007100                 20  ERROR-CODE                PIC  X(04)
007200                                               OCCURS 10 TIMES.
007210         10  FUND-NUMBER                       PIC X(03).
007211         10  FILLER                            PIC X(38).
007220     05  BROKER-DEALER-INFO.
007230         10  TRADE-PARTNER-ID-NUM              PIC X(20).
007240         10  CLEARINGHOUSE-NAME                PIC X(30).
007250         10  TRADE-PARTNER-CTL-NUM             PIC X(30).
007260         10  CLEARINGHOUSE-CTL-NUM             PIC X(30).
007270         10  DISTRIB-CUST-ACCT-NUM             PIC X(30).
007280         10  DISTRIB-TRX-ID-NUM                PIC X(30).
007290         10  APPLICATION-CTL-NUM               PIC X(20).
007291         10  FILLER-FUTURE-USE                 PIC X(68).
007300     05  TRANSACTION-INFORMATION.
007400         10  POLICY-ADMIN-INFO.
007500             15  LINE-OF-BUSINESS-CODE       PIC X(3).
007600             15  MARKET-GROUP-CODE           PIC X(4).
007700             15  SERVICING-AGENCY-CODE       PIC X(6).
007800             15  SERVICING-AGENT-NUMBER.
007900                 20  SERVICING-AGENT         PIC X(10).
008000                 20  SERVICING-AGENT-PROFILE PIC X(3).
008010             15  ISSUE-STATE                 PIC X(3).
008020             15  QUALIFICATION-CODE          PIC X.
008030             15  GROUP-IND-CODE              PIC X.
008040             15  PENSION-CODE                PIC X.
008050             15  PARTICIPATION-CODE          PIC X.
008100             15  CPM-COUNTER-X.
008101                 20  CPM-COUNTER             PIC S9(3) COMP-3.
008110             15  RESIDENT-STATE              PIC X(3).
008120             15  ISSUE-COUNTY                PIC X(6).
008130**** START ********* 07/15/02 ****** ALLMOD1 ******* V216 *******
008200***          15  FILLER                      PIC X(73).
008300             15  STATUTORY-COMPANY-CODE      PIC X(3).
008310             15  NUMBER-OF-LIVES             PIC S9(7) COMP-3.    ESM062
008320             15  INSURED-LAST-NAME           PIC X(35).           ESM077
008330             15  NAME-CHANGE-SW              PIC X(01).           ESM077
008340                 88  CHANGE-NAME             VALUE 'Y'.           ESM077
008350             15  FILLER                      PIC X(30).           ESM077
008400*            15  FILLER                      PIC X(66).           ESM062
008410*            15  FILLER                      PIC X(70).           ESM062
008500****  END  ********* 07/15/02 ****** ALLMOD1 ******* V216 *******
