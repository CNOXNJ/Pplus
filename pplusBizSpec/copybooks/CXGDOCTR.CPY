000100*& DOS 01
000200*01  CONTRACT-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*    ID        DATE     PGRM              DESCRIPTION            *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH1.5    11/11/2002  8422   DATA INTEGRITY                    *
000900* ENH669    02/21/2003 Z001309 INHERITANCE/DEFAULTING OF         * ENH669
001000*                              DISTRIBUTOR ATTRIBUTES            * ENH669
001100* ESM061   0955 11/04  VESTING AND REVERSION OPTIONS AND RULES   * ESM061
001200*                      ENHANCEMENT.                              * ESM061
001300* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
001400*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001500*                       MODULE OTIOCTR                           * PP0810
001600*                                                                *
001700*=================================================================
001800   03  NUMBER-OF-OCCURRENCES     PIC 99.
001900   03  PPLUS-CONTRACT OCCURS 99 TIMES.
002000       05  CONTRACT-SEGMENT-KEY.
002100           10  COMPANY-CODE                 PIC X(03).
002200           10  AGENT-ID                     PIC X(10).
002300           10  SEGMENT-ID                   PIC X(02).
002400           10  CONTRACT-TYPE                PIC X(06).
002500           10  TERMINATION-DATE             PIC 9(08).
002600           10  FILLER                       PIC X(16).
002700       05  TEMPLATE-ID                      PIC X(10).             ENH669
002800       05  LAST-CHANGE-OPERATOR             PIC X(08).
002900       05  LAST-CHANGE-DATE                 PIC 9(08).
003000       05  EFFECTIVE-DATE                   PIC 9(08).
003100       05  STATUS-CODE                      PIC X(01).
003200       05  FILLER                           PIC X(02).
003300       05  REPLACEMENT-CONTRACT-TYPE        PIC X(06).
003400       05  COMMISSION-VESTING-CODE          PIC X(01).
003500       05  COMMISSION-VESTING-DURATION      PIC 9(02).
003600       05  ABC-QUALIFIER                    PIC X(01).
003700       05  ABC-FACTOR                       PIC 9(02).
003800       05  PREVIOUS-CONTRACT-TYPE           PIC X(06).
003900       05  SERVICE-FEE-VESTING-CODE         PIC X(01).
004000       05  SERVICE-FEE-VESTING-DURATION     PIC 9(02).
004100       05  EXP-ALLOWANCE-VESTING-CODE       PIC X(01).
004200       05  EXP-ALLOWANCE-VESTING-DURATION   PIC 9(02).
004300       05  ABC-VESTING-CODE                 PIC X(01).
004400       05  ABC-VESTING-DURATION             PIC 9(02).
004500       05  TIME-STAMP                       PIC X(26).             ENH1.5
004600       05  TEMPLATE-IND                     PIC X(01).             ENH669
004700       05  VESTING-RULE                     PIC X(01).             ESM061
004800       05  DURATION-CALC-RULE               PIC X(01).             ESM061
