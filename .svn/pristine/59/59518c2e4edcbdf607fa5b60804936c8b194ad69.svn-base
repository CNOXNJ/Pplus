000100*& DOS 01
000200*01  CONTRACT-ADD-RECORD-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR #  DATE     ID   RLSE DESCRIPTION                          *
000900* ENH669    02/21/2003 Z001309 INHERITANCE/DEFAULTING OF         * ENH669
001000*                              DISTRIBUTOR ATTRIBUTES            * ENH669
001100* ESM061 09/29/2004    Z000955 COMPANY VESTING PROCESS           * ESM061
001200* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
001300*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001400*                       MODULE OTXOAD1                           * PP0810
001500*                                                                *
001600*=================================================================
001700     05  CONTRACT-SEGMENT-KEY.
001800         10  COMPANY-CODE                 PIC X(03).
001900         10  AGENT-ID                     PIC X(10).
002000         10  SEGMENT-ID                   PIC X(02).
002100             88  CONTRACT-SEGMENT-ID VALUE 'CO'.
002200         10  CONTRACT-TYPE                PIC X(06).
002300         10  TERMINATION-DATE.
002400             15  TERMINATION-YYYY         PIC 9(04).
002500             15  TERMINATION-MM           PIC 9(02).
002600             15  TERMINATION-DD           PIC 9(02).
002700         10  TERMINATION-DATE-R           REDEFINES
002800             TERMINATION-DATE             PIC 9(08).
002900         10  FILLER                       PIC X(16).
003000     05  TEMPLATE-ID                      PIC X(10).               ENH669
003100     05  LAST-CHANGE-OPERATOR             PIC X(08).
003200     05  LAST-CHANGE-DATE.
003300         10  LAST-CHANGE-YYYY             PIC 9(04).
003400         10  LAST-CHANGE-MM               PIC 9(02).
003500         10  LAST-CHANGE-DD               PIC 9(02).
003600     05  LAST-CHANGE-DATE-R               REDEFINES
003700         LAST-CHANGE-DATE                 PIC 9(08).
003800     05  EFFECTIVE-DATE.
003900         10  EFFECTIVE-YYYY               PIC 9(04).
004000         10  EFFECTIVE-MM                 PIC 9(02).
004100         10  EFFECTIVE-DD                 PIC 9(02).
004200     05  EFFECTIVE-DATE-R                 REDEFINES
004300         EFFECTIVE-DATE                   PIC 9(08).
004400     05  STATUS-CODE                      PIC X(01).
004500         88  ACTIVE-STATUS                VALUE 'A'.
004600         88  REPLACED-STATUS              VALUE 'R'.
004700         88  TERMINATED-STATUS            VALUE 'T'.
004800         88  INACTIVE-STATUS              VALUE 'I'.
004900     05  FILLER                           PIC X(02).
005000     05  REPLACEMENT-CONTRACT-TYPE        PIC X(06).
005100     05  COMMISSION-VESTING-CODE          PIC X(01).
005200         88  NO-VESTING                   VALUE 'N'.
005300         88  VESTING-ON-POLICY-BASIS      VALUE 'P'.
005400         88  VESTING-ON-CONTRACT-BASIS    VALUE 'C'.
005500         88  VESTING-ALLOWED              VALUE 'P' 'C'.
005600     05  COMMISSION-VESTING-DURATION      PIC 9(02).
005700     05  ABC-QUALIFIER                    PIC X(01).
005800         88  CONTRACT-EFF-DATE-BASED-ABC  VALUE 'C'.
005900         88  POLICY-DURATION-BASED-ABC    VALUE 'P'.
006000         88  NO-ABC-RESTRICTIONS          VALUE 'I'.
006100         88  ABC-PAYABLE                  VALUES 'C' 'P' 'I' .
006200         88  ABC-NOT-PAYABLE              VALUE 'N'.
006300     05  ABC-FACTOR                       PIC 9(02).
006400     05  PREVIOUS-CONTRACT-TYPE           PIC X(06).
006500     05  SERVICE-FEE-VESTING-CODE         PIC X(01).
006600         88  NO-VESTING                   VALUE 'N'.
006700         88  VESTING-ON-POLICY-BASIS      VALUE 'P'.
006800         88  VESTING-ON-CONTRACT-BASIS    VALUE 'C'.
006900         88  VESTING-ALLOWED              VALUE 'P' 'C'.
007000     05  SERVICE-FEE-VESTING-DURATION     PIC 9(02).
007100     05  EXP-ALLOWANCE-VESTING-CODE       PIC X(01).
007200         88  NO-VESTING                   VALUE 'N'.
007300         88  VESTING-ON-POLICY-BASIS      VALUE 'P'.
007400         88  VESTING-ON-CONTRACT-BASIS    VALUE 'C'.
007500         88  VESTING-ALLOWED              VALUE 'P' 'C'.
007600     05  EXP-ALLOWANCE-VESTING-DURATION   PIC 9(02).
007700     05  ABC-VESTING-CODE                 PIC X(01).
007800         88  NO-VESTING                   VALUE 'N'.
007900         88  VESTING-ON-POLICY-BASIS      VALUE 'P'.
008000         88  VESTING-ON-CONTRACT-BASIS    VALUE 'C'.
008100         88  VESTING-ALLOWED              VALUE 'P' 'C'.
008200     05  ABC-VESTING-DURATION             PIC 9(02).
008300     05  TIME-STAMP                       PIC X(26).               ENH1.5
008400     05  TEMPLATE-IND                     PIC X(01).               ENH669
008500     05  VESTING-RULE                     PIC X(01).               ESM061
008600     05  DURATION-CALC-RULE               PIC X(01).               ESM061
008700     05  NEW-TERM-DATE.
008800         10  NEW-TERM-YYYY                PIC 9(04).
008900         10  NEW-TERM-MM                  PIC 9(02).
009000         10  NEW-TERM-DD                  PIC 9(02).
